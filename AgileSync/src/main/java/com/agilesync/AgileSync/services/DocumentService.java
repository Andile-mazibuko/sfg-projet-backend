package com.agilesync.AgileSync.services;

import com.agilesync.AgileSync.dto.DocumentResponse;
import com.agilesync.AgileSync.model.Document;
import com.agilesync.AgileSync.model.User;
import com.agilesync.AgileSync.repo.DocumentRepository;
import com.agilesync.AgileSync.repo.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {
    private DocumentRepository documentRepository;
    private UserRepository userRepository;

    public DocumentService(DocumentRepository documentRepository, UserRepository userRepository) {
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
    }
    public List<DocumentResponse> upload(Long id, MultipartFile file)throws Exception{

        User user = userRepository.findById(id).orElseThrow();

        Document doc = new Document();
        doc.setUser(user);
        doc.setStatus("Uploaded");
        doc.setFileName(file.getOriginalFilename());
        doc.setFileBytes(file.getBytes());
        this.documentRepository.save(doc);

        return this.documentRepository.findByUserId(id)
                .stream()
                .map(d -> new DocumentResponse(
                        d.getId(),
                        d.getFileName(),
                        d.getStatus(),
                        d.getUploadDate(),
                        d.getUserName()
                ))
                .toList();
    }

    public List<DocumentResponse> getUserDocuments(Long id){
        return this.documentRepository.findByUserId(id);
    }

    public byte[] getDocument(Long id){
        Document doc = this.documentRepository.findById(id).orElseThrow();
        return doc.getFileBytes();
    }
}
