package com.agilesync.AgileSync.repo;

import com.agilesync.AgileSync.model.Document;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByFileName(String fileName);
}
