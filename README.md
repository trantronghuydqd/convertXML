# 🏨 Ứng Dụng Khai Báo Lưu Trú

Ứng dụng web hỗ trợ chuyển đổi dữ liệu khách lưu trú từ định dạng CSV sang XML phục vụ khai báo với cơ quan chức năng.

## ✨ Tính Năng Chính

-   **Tải lên file CSV**: Hỗ trợ kéo thả hoặc chọn file từ máy tính.
-   **Xem trước dữ liệu**: Hiển thị danh sách khách trong file CSV đã tải lên.
-   **Chọn khách hàng**: Cho phép chọn từng khách hoặc chọn tất cả.
-   **Xuất file XML**: Chuyển đổi dữ liệu khách đã chọn sang định dạng XML và tải về máy tính.

## 🚀 Cách Sử Dụng

1. **Tải lên file CSV**: Kéo thả file vào khu vực chỉ định hoặc nhấn nút "Chọn File CSV".
2. **Xem trước và chọn khách**: Kiểm tra danh sách khách, sử dụng checkbox để chọn khách cần xuất.
3. **Xuất file XML**: Nhấn nút "Xuất XML" để tải về file XML chứa dữ liệu khách đã chọn.

## 📦 Cài Đặt

### Yêu Cầu Hệ Thống

-   Node.js phiên bản 14 trở lên
-   npm hoặc yarn

### Bước 1: Tải Về Dự Án

```bash
# Nếu có git
git clone <repository-url>
cd convert

# Hoặc giải nén file zip vào thư mục
```

### Bước 2: Cài Đặt Backend

```bash
# Di chuyển vào thư mục backend
cd backend

# Cài đặt các package
npm install
```

### Bước 3: Cài Đặt Frontend

```bash
# Mở terminal mới, di chuyển vào thư mục frontend
cd frontend

# Cài đặt các package
npm install
```

## 🎯 Chạy Ứng Dụng

### Cách 1: Chạy Riêng Backend và Frontend

**Terminal 1 - Chạy Backend:**

```bash
cd backend
npm start
```

Backend sẽ chạy tại: `http://localhost:5000`

**Terminal 2 - Chạy Frontend:**

```bash
cd frontend
npm start
```

Frontend sẽ tự động mở tại: `http://localhost:3000`

### Cách 2: Chạy Cả Hai Cùng Lúc (Khuyến nghị)

Từ thư mục gốc của project:

```bash
# Cài đặt concurrently (nếu chưa có)
npm install -g concurrently

# Chạy cả backend và frontend
npm run dev
```

### Cách 3: Build Production

**Build Frontend:**

```bash
cd frontend
npm run build
```

**Chạy Production:**

```bash
cd backend
npm run prod
```

Ứng dụng sẽ chạy tại: `http://localhost:5000`

## 🔧 Cấu Hình

### Backend (backend/server.js)

-   Port mặc định: `5000`
-   Có thể thay đổi bằng biến môi trường `PORT`

### Frontend (frontend/package.json)

-   Port mặc định: `3000`
-   Proxy đến backend: `http://localhost:5000`

## 📋 Định Dạng File CSV

File CSV cần có định dạng chuẩn với các cột dữ liệu tương ứng. Vui lòng tham khảo file mẫu để biết thêm chi tiết.

## 🛠️ Công Nghệ Sử Dụng

-   **Frontend**: React, React-Bootstrap
-   **Backend**: Node.js, Express
-   **Cơ sở dữ liệu**: MongoDB (nếu có)

## 💡 Lưu Ý

-   Đảm bảo rằng file CSV có định dạng đúng trước khi tải lên.
-   Kiểm tra kỹ dữ liệu trước khi xuất file XML.

## 🆘 Xử Lý Lỗi

Nếu gặp lỗi khi sử dụng:

1. **"Lỗi upload file"**: Kiểm tra định dạng file CSV có đúng không
2. **"Lỗi xuất XML"**: Đảm bảo đã chọn ít nhất 1 khách
3. File không tải về: Kiểm tra trình duyệt có chặn popup không
4. **Backend không kết nối được**:
    - Kiểm tra port 5000 có bị chiếm không
    - Chạy lại `npm install` trong thư mục backend
5. **Frontend không khởi động**:
    - Xóa thư mục `node_modules` và file `package-lock.json`
    - Chạy lại `npm install`

## 📁 Cấu Trúc Thư Mục

```
convert/
├── backend/           # Server Node.js
│   ├── server.js      # File chính backend
│   ├── package.json   # Dependencies backend
│   └── uploads/       # Thư mục lưu file tạm
├── frontend/          # React app
│   ├── src/
│   │   ├── App.js     # Component chính
│   │   └── App.css    # Styles
│   ├── public/
│   └── package.json   # Dependencies frontend
└── README.md          # File này
```

## 📞 Hỗ Trợ

Nếu cần hỗ trợ hoặc gặp vấn đề, vui lòng liên hệ quản trị viên.

---

**Phiên bản**: 1.0.0  
**Cập nhật lần cuối**: 2024
