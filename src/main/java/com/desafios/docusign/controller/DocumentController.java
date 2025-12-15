package com.desafios.docusign.controller;

import com.desafios.docusign.domain.model.Document;
import com.desafios.docusign.service.DocumentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<String> create(
            @RequestParam("title") String title,
            @RequestParam("file") MultipartFile file) throws IOException {

        Document doc = service.createDocument(title, file.getBytes(), file.getOriginalFilename());
        return ResponseEntity.ok("Documento criado com ID: " + doc.getId() + " - Versão: 1");
    }

    @PostMapping(value = "/{id}/versions", consumes = "multipart/form-data")
    public ResponseEntity<String> newVersion(
            @PathVariable Long id,
            @RequestParam("file") MultipartFile file) throws IOException {

        Document doc = service.uploadNewVersion(id, file.getBytes(), file.getOriginalFilename());
        int version = doc.getLastVersion().getVersionNumber();
        return ResponseEntity.ok("Nova versão criada: " + version);
    }
}