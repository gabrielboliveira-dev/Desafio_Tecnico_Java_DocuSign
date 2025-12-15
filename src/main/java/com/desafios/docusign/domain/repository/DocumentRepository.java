package com.desafios.docusign.domain.repository;

import com.desafios.docusign.domain.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentRepository extends JpaRepository <Document, Long> {
}
