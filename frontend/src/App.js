import React, { useState, useRef } from "react";
import axios from "axios";
import {
    Container,
    Row,
    Col,
    Card,
    Button,
    Table,
    Form,
    Alert,
} from "react-bootstrap";
import "./App.css";

function App() {
    const [guests, setGuests] = useState([]);
    const [selected, setSelected] = useState([]);
    const [filename, setFilename] = useState("");
    const [dragOver, setDragOver] = useState(false);
    const [error, setError] = useState("");
    const [loading, setLoading] = useState(false);
    const fileInputRef = useRef(null);

    const handleFileUpload = async (file) => {
        if (!file) return;

        const formData = new FormData();
        formData.append("file", file);

        setLoading(true);
        setError("");

        try {
            const res = await axios.post("/api/upload", formData);
            setGuests(res.data.guests);
            setFilename(res.data.filename);
            setSelected(res.data.guests.map((_, i) => i));
        } catch (err) {
            setError(err.response?.data?.error || "Lỗi upload file");
        } finally {
            setLoading(false);
        }
    };

    const handleDrop = (e) => {
        e.preventDefault();
        setDragOver(false);
        const file = e.dataTransfer.files[0];
        if (file) handleFileUpload(file);
    };

    const handleExport = async () => {
        setLoading(true);
        setError("");

        try {
            const res = await axios.post(
                "/api/export",
                {
                    selected,
                    outName: filename.replace(".csv", ""),
                },
                { responseType: "blob" }
            );

            const url = window.URL.createObjectURL(new Blob([res.data]));
            const link = document.createElement("a");
            link.href = url;
            link.setAttribute("download", filename.replace(".csv", ".xml"));
            document.body.appendChild(link);
            link.click();
            link.remove();
        } catch (err) {
            setError("Lỗi xuất XML");
        } finally {
            setLoading(false);
        }
    };

    const toggleSelect = (idx) => {
        setSelected((prev) =>
            prev.includes(idx) ? prev.filter((i) => i !== idx) : [...prev, idx]
        );
    };

    const toggleSelectAll = () => {
        setSelected(
            selected.length === guests.length ? [] : guests.map((_, i) => i)
        );
    };

    const resetUpload = () => {
        setGuests([]);
        setSelected([]);
        setFilename("");
        setError("");
    };

    return (
        <Container className="py-5">
            <Row className="mb-4">
                <Col>
                    <h1 className="text-center text-primary">
                        <i className="bi bi-building"></i> Khai Báo Lưu Trú
                    </h1>
                    <p className="text-center text-muted">
                        Upload CSV → Chọn khách → Xuất XML
                    </p>
                </Col>
            </Row>

            {error && (
                <Alert
                    variant="danger"
                    dismissible
                    onClose={() => setError("")}
                >
                    {error}
                </Alert>
            )}

            {guests.length === 0 ? (
                <Card className="shadow-sm">
                    <Card.Body className="p-5">
                        <div
                            className={`text-center p-5 border rounded ${
                                dragOver
                                    ? "border-primary bg-light"
                                    : "border-secondary"
                            }`}
                            style={{
                                borderStyle: "dashed",
                                borderWidth: "3px",
                            }}
                            onDrop={handleDrop}
                            onDragOver={(e) => {
                                e.preventDefault();
                                setDragOver(true);
                            }}
                            onDragLeave={() => setDragOver(false)}
                        >
                            <i className="bi bi-cloud-upload display-1 text-muted"></i>
                            <h4 className="mt-3">Kéo thả file CSV vào đây</h4>
                            <p className="text-muted">hoặc</p>
                            <input
                                ref={fileInputRef}
                                type="file"
                                accept=".csv"
                                onChange={(e) =>
                                    handleFileUpload(e.target.files[0])
                                }
                                style={{ display: "none" }}
                            />
                            <Button
                                variant="primary"
                                size="lg"
                                onClick={() => fileInputRef.current.click()}
                                disabled={loading}
                            >
                                {loading ? "Đang xử lý..." : "Chọn File CSV"}
                            </Button>
                        </div>
                    </Card.Body>
                </Card>
            ) : (
                <>
                    <Card className="shadow-sm mb-4">
                        <Card.Body>
                            <Row className="align-items-center">
                                <Col>
                                    <h5 className="mb-0">
                                        <i className="bi bi-file-earmark-text"></i>{" "}
                                        {filename}
                                    </h5>
                                    <small className="text-muted">
                                        {guests.length} khách
                                    </small>
                                </Col>
                                <Col xs="auto">
                                    <Button
                                        variant="outline-secondary"
                                        size="sm"
                                        onClick={resetUpload}
                                        className="me-2"
                                    >
                                        <i className="bi bi-arrow-left"></i>{" "}
                                        Upload lại
                                    </Button>
                                    <Button
                                        variant="success"
                                        onClick={handleExport}
                                        disabled={
                                            selected.length === 0 || loading
                                        }
                                    >
                                        <i className="bi bi-download"></i> Xuất
                                        XML ({selected.length})
                                    </Button>
                                </Col>
                            </Row>
                        </Card.Body>
                    </Card>

                    <Card className="shadow-sm">
                        <Card.Body className="p-0">
                            <div className="table-responsive">
                                <Table hover className="mb-0">
                                    <thead
                                        style={{ backgroundColor: "#f8f9fa" }}
                                    >
                                        <tr>
                                            <th style={{ width: "50px" }}>
                                                <Form.Check
                                                    type="checkbox"
                                                    checked={
                                                        selected.length ===
                                                        guests.length
                                                    }
                                                    onChange={toggleSelectAll}
                                                />
                                            </th>
                                            <th>STT</th>
                                            <th>Họ Tên</th>
                                            <th>Ngày Sinh</th>
                                            <th>Giới Tính</th>
                                            <th>Quốc Tịch</th>
                                            <th>Hộ Chiếu</th>
                                            <th>Phòng</th>
                                            <th>Ngày Đến</th>
                                            <th>Ngày Đi</th>
                                        </tr>
                                    </thead>
                                    <tbody>
                                        {guests.map((g, i) => (
                                            <tr
                                                key={i}
                                                style={{
                                                    backgroundColor:
                                                        selected.includes(i)
                                                            ? "#e7f3ff"
                                                            : "transparent",
                                                    cursor: "pointer",
                                                }}
                                                onClick={() => toggleSelect(i)}
                                            >
                                                <td>
                                                    <Form.Check
                                                        type="checkbox"
                                                        checked={selected.includes(
                                                            i
                                                        )}
                                                        onChange={() =>
                                                            toggleSelect(i)
                                                        }
                                                        onClick={(e) =>
                                                            e.stopPropagation()
                                                        }
                                                    />
                                                </td>
                                                <td>{g.soThuTu}</td>
                                                <td>{g.hoTen}</td>
                                                <td>{g.ngaySinh}</td>
                                                <td>{g.gioiTinh}</td>
                                                <td>{g.maQuocTich}</td>
                                                <td>{g.soHoChieu}</td>
                                                <td>{g.soPhong}</td>
                                                <td>{g.ngayDen}</td>
                                                <td>{g.ngayDiDuKien}</td>
                                            </tr>
                                        ))}
                                    </tbody>
                                </Table>
                            </div>
                        </Card.Body>
                    </Card>
                </>
            )}
        </Container>
    );
}

export default App;
