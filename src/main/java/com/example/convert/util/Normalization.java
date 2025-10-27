package com.example.convert.util;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class Normalization {
    private static final List<String> DATE_FORMATS = List.of(
        "dd/MM/yyyy", "dd-MM-yyyy", "yyyy-MM-dd", "MM/dd/yyyy", "dd.MM.yyyy", "yyyyMMdd"
    );

    public static String normalizeHeader(String s) {
        if (s == null) return "";
        String t = java.text.Normalizer.normalize(s.trim().toLowerCase(), java.text.Normalizer.Form.NFD)
            .replaceAll("\\p{M}", "");
        t = t.replaceAll("[^a-z0-9]+", "_");
        return t.replaceAll("^_|_$", "");
    }

    public static String coerceGender(String v) {
        if (v == null) return "";
        String s = v.trim().toUpperCase();
        if (Set.of("M", "F").contains(s)) return s;
        if (Set.of("NAM", "MALE", "B", "BOY").contains(s)) return "M";
        if (Set.of("NU", "NỮ", "FEMALE", "GIRL").contains(s)) return "F";
        return s;
    }

    public static String coerceCalendar(String v) {
        if (v == null || v.isBlank()) return "D";
        String s = v.trim().toUpperCase();
        if (Set.of("D", "DL", "DUONG", "DUONG_LICH", "DUONGLICH").contains(s)) return "D";
        if (Set.of("A", "AL", "AM", "AM_LICH", "AMLICH").contains(s)) return "A";
        return s;
    }

    public static String coerceDate(String v) {
        if (v == null || v.isBlank()) return v;
        for (String fmt : DATE_FORMATS) {
            try {
                var sdf = new SimpleDateFormat(fmt);
                sdf.setLenient(false);
                Date d = sdf.parse(v.trim());
                return new SimpleDateFormat("dd/MM/yyyy").format(d);
            } catch (Exception ignored) {}
        }
        return v;
    }
}
