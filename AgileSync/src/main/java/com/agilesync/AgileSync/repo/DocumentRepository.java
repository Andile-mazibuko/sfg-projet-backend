package com.agilesync.AgileSync.repo;

import com.agilesync.AgileSync.dto.DocumentResponse;
import com.agilesync.AgileSync.model.Document;
import com.agilesync.AgileSync.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface DocumentRepository extends JpaRepository<Document, Long> {
    List<Document> findByFileName(String fileName);
    @Query("""
    SELECT new com.agilesync.AgileSync.dto.DocumentResponse(
        d.id,
        d.fileName,
        d.status,
        d.uploadDate,
        u.userName
    )
    FROM Document d
    JOIN d.user u
    WHERE u.id = :userId
""")
    List<DocumentResponse> findByUserId(@Param("userId") Long userId);
}
