package com.agilesync.AgileSync.services;

import com.agilesync.AgileSync.dto.AiProjectResponse;
import com.agilesync.AgileSync.dto.DocumentResponse;
import com.agilesync.AgileSync.model.Document;
import com.agilesync.AgileSync.model.Sprint;
import com.agilesync.AgileSync.model.User;
import com.agilesync.AgileSync.model.UserStory;
import com.agilesync.AgileSync.repo.DocumentRepository;
import com.agilesync.AgileSync.repo.SprintRepo;
import com.agilesync.AgileSync.repo.UserRepository;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {
    private DocumentRepository documentRepository;
    private UserRepository userRepository;
    private SprintRepo sprintRepo;

    public DocumentService(DocumentRepository documentRepository, UserRepository userRepository, SprintRepo sprintRepo) {
        this.documentRepository = documentRepository;
        this.userRepository = userRepository;
        this.sprintRepo = sprintRepo;
    }

    public Document upload(Long id, MultipartFile file)throws Exception{

        User user = userRepository.findById(id).orElseThrow();

        Document doc = new Document();
        doc.setUser(user);
        doc.setStatus("Unprocessed");
        doc.setFileName(file.getOriginalFilename());
        doc.setFileBytes(file.getBytes());
        return this.documentRepository.save(doc);

//        return this.documentRepository.findByUserId(id)
//                .stream()
//                .map(d -> new DocumentResponse(
//                        d.getId(),
//                        d.getFileName(),
//                        d.getStatus(),
//                        d.getUploadDate(),
//                        d.getUserName()
//                ))
//                .toList();
    }

    public String getDocumentText(Document doc) throws IOException {
        PDDocument pdDocument = PDDocument.load(doc.getFileBytes());
        PDFTextStripper textStripper = new PDFTextStripper();

        String pdfText = textStripper.getText(pdDocument);
        pdDocument.close();


        return pdfText;


    }
    public List<DocumentResponse> getUserDocuments(Long id){
        return this.documentRepository.findByUserId(id);
    }

    public byte[] getDocument(Long id){
        Document doc = this.documentRepository.findById(id).orElseThrow();
        return doc.getFileBytes();
    }

    /**
     *
     * @param doc - document to update
     * @param status - new status
     */
    public void updateDocStatus(Document doc, String status){
        doc.setStatus(status);
        this.documentRepository.save(doc);
    }

    /**
     * Generate sprints and user stories from sprints
     * @param response - AI response
     */
    public void generateSprints(Document doc,AiProjectResponse response){

        for(Sprint s: response.getSprints()){
            s.setDoc(doc);
            for(UserStory userStory: s.getStories()){
                userStory.setSprint(s);
            }
            sprintRepo.save(s);
        }
        //this.sprintRepo.
    }
}
