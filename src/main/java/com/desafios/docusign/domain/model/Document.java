package com.desafios.docusign.domain.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "documents")
public class Document {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "document", cascade = CascadeType.ALL)
    private List<DocumentVersion> versions = new ArrayList<>();

    protected Document() {}

    public Document(String title) {
        this.title = title;
        this.createdAt = LocalDateTime.now();
    }

    public void addVersion(DocumentVersion version) {
        this.versions.add(version);
        version.setDocument(this);
    }

    public DocumentVersion getLastVersion() {
        if (versions.isEmpty()) return null;
        return versions.get(versions.size() - 1);
    }

    // Getters
    public Long getId() { return id; }
    public String getTitle() { return title; }
    public List<DocumentVersion> getVersions() { return versions; }
}