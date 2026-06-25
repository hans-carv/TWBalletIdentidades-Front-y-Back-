package com.qv.ballet_api.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload-novedades")
public class FileUploadController {

    private final String UPLOAD_DIR = "uploads-novedades/";

    @PostMapping
    public ResponseEntity<Map<String, String>> uploadFile(@RequestParam("file") MultipartFile file) {
        Map<String, String> response = new HashMap<>();
        try {
            File directory = new File(UPLOAD_DIR);
            if (!directory.exists()) directory.mkdirs();

            String fileName = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
            Path filePath = Paths.get(UPLOAD_DIR + fileName);
            Files.write(filePath, file.getBytes());

            String fileUrl = "http://localhost:8000/uploads-novedades/" + fileName;
            response.put("url", fileUrl);

            return ResponseEntity.ok(response);
        } catch (IOException e) {
            response.put("error", "Error al subir la imagen");
            return ResponseEntity.internalServerError().body(response);
        }
    }
}