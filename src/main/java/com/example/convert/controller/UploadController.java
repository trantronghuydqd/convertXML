package com.example.convert.controller;

import com.example.convert.model.GuestInfo;
import com.example.convert.service.CsvGuestParser;
import com.example.convert.service.XmlExportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
public class UploadController {

    private final CsvGuestParser csvGuestParser;
    private final XmlExportService xmlExportService;
    private List<GuestInfo> cachedGuests;

    public UploadController(CsvGuestParser csvGuestParser, XmlExportService xmlExportService) {
        this.csvGuestParser = csvGuestParser;
        this.xmlExportService = xmlExportService;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> upload(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body(Map.of("error", "File không được để trống"));
            }
            cachedGuests = csvGuestParser.parse(file.getInputStream());
            return ResponseEntity.ok(Map.of(
                "success", true,
                "guests", cachedGuests,
                "filename", file.getOriginalFilename()
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PostMapping("/export")
    public ResponseEntity<byte[]> export(@RequestBody Map<String, Object> payload) {
        try {
            @SuppressWarnings("unchecked")
            List<Integer> selectedIdx = (List<Integer>) payload.get("selected");
            String outName = (String) payload.getOrDefault("outName", "");

            if (cachedGuests == null || cachedGuests.isEmpty()) {
                return ResponseEntity.badRequest().build();
            }

            List<GuestInfo> picked = selectedIdx.stream()
                .filter(i -> i >= 0 && i < cachedGuests.size())
                .map(cachedGuests::get)
                .collect(Collectors.toList());

            return xmlExportService.export(picked, outName);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
}
