package com.agilesync.AgileSync.controllers;

import com.agilesync.AgileSync.dto.AiProjectResponse;
import com.agilesync.AgileSync.dto.DocumentResponse;
import com.agilesync.AgileSync.model.Document;
import com.agilesync.AgileSync.services.AiService;
import com.agilesync.AgileSync.services.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/doc")
public class DocumentController {
    @Autowired
    private DocumentService documentService;
    @Autowired
    private AiService aiService;

    @PostMapping(value = "/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> upload(@RequestParam("id") Long id, @RequestParam("file") MultipartFile file ){

        Map<String, Object> response = new HashMap<>();
        try{
            Document doc = this.documentService.upload(id,file);

            this.documentService.updateDocStatus(doc,"Processing");
            String text = this.documentService.getDocumentText(doc);

            AiProjectResponse resp = (AiProjectResponse)this.aiService.generateProjectPlan(text);
            this.documentService.generateSprints(doc,resp);

            this.documentService.updateDocStatus(doc,"Processed");

            response.put("status", 200);
            response.put("document", doc);


        } catch (Exception e) {
            response.put("status", 500);
            response.put("error",e.getMessage());
            System.out.println(e.getMessage());

        }
        return response;

    }

    @GetMapping("/{id}")
    public ResponseEntity<byte[]> getDocument(@PathVariable Long id ){
        Map<String, Object> response = new HashMap<>();

        byte[] file = documentService.getDocument(id);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(file);

    }
    @PostMapping("/test/ai")
    public Object testGemini() {
        String brdTest = "Business Requirements Document (BRD)\n" +
                "Project: Online Banking System\n" +
                "1. Introduction\n" +
                "This document outlines the business requirements for an online banking system.\n" +
                "2. Functional Requirements\n" +
                "The system shall allow a Customer to create an account.\n" +
                "The system shall allow a Customer to log in using email and password.\n" +
                "The system shall allow a Customer to view account balance.\n" +
                "The system shall allow a Customer to transfer funds to another account.\n" +
                "The system shall allow an Admin to deactivate user accounts.\n" +
                "3. Non-Functional Requirements\n" +
                "The system shall respond within 2 seconds for all user actions.\n" +
                "The system shall ensure data is encrypted during transmission.\n" +
                "4. Assumptions\n" +
                "Users have access to the internet.\n" +
                "All transactions are logged for auditing purposes.";
        Object resp = null;
        try {
            resp = aiService.generateProjectPlan(brdTest);

        } catch (Exception e) {
            resp = e.getMessage();
        }


        return resp;
    }
}
