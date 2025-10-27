package com.example.convert.service;

import com.example.convert.model.GuestInfo;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.w3c.dom.*;

import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.*;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;

@Service
public class XmlExportService {
    public ResponseEntity<byte[]> export(List<GuestInfo> guests, String fileNameHint) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
        Element root = doc.createElement("KHAI_BAO_TAM_TRU");
        doc.appendChild(root);

        for (GuestInfo g : guests) {
            Element e = doc.createElement("THONG_TIN_KHACH");
            root.appendChild(e);
            add(doc, e, "so_thu_tu", g.getSoThuTu());
            add(doc, e, "ho_ten", g.getHoTen());
            add(doc, e, "ngay_sinh", g.getNgaySinh());
            add(doc, e, "ngay_sinh_dung_den", g.getNgaySinhDungDen());
            add(doc, e, "gioi_tinh", g.getGioiTinh());
            add(doc, e, "ma_quoc_tich", g.getMaQuocTich());
            add(doc, e, "so_ho_chieu", g.getSoHoChieu());
            add(doc, e, "so_phong", g.getSoPhong());
            add(doc, e, "ngay_den", g.getNgayDen());
            add(doc, e, "ngay_di_du_kien", g.getNgayDiDuKien());
            add(doc, e, "ngay_tra_phong", g.getNgayTraPhong());
        }

        Transformer tf = TransformerFactory.newInstance().newTransformer();
        tf.setOutputProperty(OutputKeys.INDENT, "yes");
        tf.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        tf.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        tf.transform(new DOMSource(doc), new StreamResult(bos));

        String outName = (fileNameHint == null || fileNameHint.isBlank())
            ? "KHAI_BAO_TAM_TRU_" + LocalDate.now() + ".xml"
            : fileNameHint.replaceAll("\\s+", "_") + ".xml";

        HttpHeaders hdr = new HttpHeaders();
        hdr.setContentType(MediaType.APPLICATION_XML);
        hdr.setContentDisposition(ContentDisposition.attachment().filename(outName, StandardCharsets.UTF_8).build());
        return ResponseEntity.ok().headers(hdr).body(bos.toByteArray());
    }

    private static void add(Document doc, Element parent, String tag, String val) {
        Element el = doc.createElement(tag);
        el.setTextContent(val == null ? "" : val);
        parent.appendChild(el);
    }
}
