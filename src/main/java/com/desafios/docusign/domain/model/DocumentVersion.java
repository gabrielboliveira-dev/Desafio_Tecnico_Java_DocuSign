package com.desafios.docusign.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "document_versions")
public class DocumentVersion {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "document_id")
    private Document document;

    private int versionNumber;

    private String storageLocation;

    private String checksum;

    private LocalDateTime createdAt;

    protected DocumentVersion() {}

    public DocumentVersion(int versionNumber, String storageLocation, String checksum) {
        this.versionNumber = versionNumber;
        this.storageLocation = storageLocation;
        this.checksum = checksum;
        this.createdAt = LocalDateTime.now();
    }

    protected void setDocument(Document document) {
        this.document = document;
    }

    public Long getId() { return id; }
    public int getVersionNumber() { return versionNumber; }
    public String getStorageLocation() { return storageLocation; }
}