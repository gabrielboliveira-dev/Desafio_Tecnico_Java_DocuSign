package com.desafios.docusign.service;

import com.desafios.docusign.domain.model.Document;
import com.desafios.docusign.domain.model.DocumentVersion;
import com.desafios.docusign.domain.port.FileStoragePort;
import com.desafios.docusign.domain.repository.DocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class DocumentService {

    private final DocumentRepository repository;
    private final FileStoragePort storagePort;

    public DocumentService(DocumentRepository repository, FileStoragePort storagePort) {
        this.repository = repository;
        this.storagePort = storagePort;
    }

    @Transactional
    public Document createDocument(String title, byte[] fileContent, String originalFileName) {
        Document document = new Document(title);
        String location = storagePort.saveFile(fileContent, originalFileName);
        DocumentVersion v1 = new DocumentVersion(1, location, "sha256-placeholder");
        document.addVersion(v1);

        return repository.save(document);
    }

    @Transactional
    public Document uploadNewVersion(Long documentId, byte[] fileContent, String fileName) {
        Document document = repository.findById(documentId)
                .orElseThrow(() -> new RuntimeException("Documento não encontrado"));

        int nextVersionNum = document.getLastVersion().getVersionNumber() + 1;

        String location = storagePort.saveFile(fileContent, fileName);
        DocumentVersion nextVersion = new DocumentVersion(nextVersionNum, location, "checksum");
        document.addVersion(nextVersion);

        return repository.save(document);
    }
}