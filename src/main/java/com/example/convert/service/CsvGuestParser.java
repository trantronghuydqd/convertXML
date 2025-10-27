package com.example.convert.service;

import com.example.convert.model.GuestInfo;
import com.example.convert.util.Normalization;
import com.opencsv.CSVReader;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.*;

@Service
public class CsvGuestParser {

    public List<GuestInfo> parse(InputStream in) throws Exception {
        try (CSVReader reader = new CSVReader(new InputStreamReader(in, StandardCharsets.UTF_8))) {
            List<GuestInfo> list = new ArrayList<>();
            String[] row;
            
            while ((row = reader.readNext()) != null) {
                // Bỏ qua dòng trống
                if (row.length == 0) continue;
                
                // Phát hiện cấu trúc: header + data trong cùng 1 dòng
                // VD: "so_thu_tu","ho_ten",...,1,"Ian Paul",...
                // Tìm vị trí bắt đầu data (sau header)
                int dataStartIdx = findDataStartIndex(row);
                
                if (dataStartIdx == -1) continue; // Không tìm thấy data
                
                GuestInfo g = new GuestInfo();
                
                // Parse theo thứ tự cột cố định
                try {
                    g.setSoThuTu(getValue(row, dataStartIdx + 0));
                    g.setHoTen(getValue(row, dataStartIdx + 1));
                    g.setNgaySinh(Normalization.coerceDate(getValue(row, dataStartIdx + 2)));
                    g.setNgaySinhDungDen(Normalization.coerceCalendar(getValue(row, dataStartIdx + 3)));
                    g.setGioiTinh(Normalization.coerceGender(getValue(row, dataStartIdx + 4)));
                    g.setMaQuocTich(getValue(row, dataStartIdx + 5));
                    g.setSoHoChieu(getValue(row, dataStartIdx + 6));
                    g.setSoPhong(getValue(row, dataStartIdx + 7));
                    g.setNgayDen(Normalization.coerceDate(getValue(row, dataStartIdx + 8)));
                    g.setNgayDiDuKien(Normalization.coerceDate(getValue(row, dataStartIdx + 9)));
                    g.setNgayTraPhong(Normalization.coerceDate(getValue(row, dataStartIdx + 10)));
                    
                    list.add(g);
                } catch (Exception e) {
                    System.err.println("Lỗi parse dòng: " + Arrays.toString(row));
                }
            }

            if (list.isEmpty()) {
                throw new IllegalArgumentException("File CSV không có dữ liệu hợp lệ");
            }

            return list;
        }
    }

    /**
     * Tìm vị trí bắt đầu của data (sau các cột header)
     * Header thường là text, data bắt đầu bằng số (so_thu_tu)
     */
    private int findDataStartIndex(String[] row) {
        for (int i = 0; i < row.length; i++) {
            String val = row[i].trim();
            // Tìm cell đầu tiên là số (so_thu_tu)
            if (val.matches("\\d+")) {
                return i;
            }
        }
        return -1;
    }

    private String getValue(String[] row, int index) {
        if (index >= 0 && index < row.length) {
            return row[index].trim();
        }
        return "";
    }
}
