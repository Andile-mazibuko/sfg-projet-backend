package com.agilesync.AgileSync.controllers;

import com.agilesync.AgileSync.dto.AiProjectResponse;
import com.agilesync.AgileSync.dto.DocumentResponse;
import com.agilesync.AgileSync.model.Document;
import com.agilesync.AgileSync.model.Sprint;
import com.agilesync.AgileSync.model.UserStory;
import com.agilesync.AgileSync.services.AiService;
import com.agilesync.AgileSync.services.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.ArrayList;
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
    public ResponseEntity<DocumentResponse> upload(@RequestParam("id") Long id, @RequestParam("file") MultipartFile file ){

        DocumentResponse doc = this.documentService.upload(id,file);
        this.documentService.processDocumentAsync(doc.getId());
        return ResponseEntity.ok(doc);
    }

    @GetMapping("/{id}")
    public ResponseEntity<DocumentResponse> getDocumentInfo(@PathVariable Long id ){
        Map<String, Object> response = new HashMap<>();

        DocumentResponse doc = documentService.getDocumentInfo(id);

        return ResponseEntity.ok(doc);

    }

    @GetMapping("/pdf/{id}")
    public ResponseEntity<byte[]> getDocument(@PathVariable Long id ){
        Map<String, Object> response = new HashMap<>();

        byte[] file = documentService.getDocument(id);

        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_PDF)
                .body(file);
    }

    @GetMapping("/last-doc-info/{userId}")
    public Object getDocumentData(@PathVariable long userId){
        Map<String, Object> resp = new HashMap<>();
        DocumentResponse doc = this.documentService.getLastProcessedDocument(userId);
        if (doc == null) {
            resp.put("document", null);
            resp.put("sprints", List.of());
            resp.put("isEmpty", true);

            return ResponseEntity.ok(resp);
        }
            List<Sprint> docSprints = this.documentService.getDocumentSprints(doc.getId());
        resp.put("document", doc);
        resp.put("sprints", docSprints);
        return ResponseEntity.ok(resp);
    }

    @GetMapping("/user/docs/{userId}")
    public ResponseEntity<Object> getUserDocuments(@PathVariable long userId){
        List<DocumentResponse> userDocs =  this.documentService.getUserDocuments(userId);
        return ResponseEntity.ok(userDocs);
    }

    @GetMapping("/process/{docId}")
    public ResponseEntity<DocumentResponse> processDocument(@PathVariable long docId) {
        System.out.println("Arrived");
        Document doc = this.documentService.getDocumentById(docId);

        this.documentService.processDocumentAsync(doc.getId());

        return ResponseEntity.ok(this.documentService.createDocResponse(doc));
    }

    @GetMapping("/sprints/{docId}")
    public ResponseEntity<List<Sprint>> getDocumentSprints(@PathVariable long docId){
        return ResponseEntity.ok(this.documentService.getDocumentSprints(docId));

    }

    @PostMapping("/add-sprints/{docId}")
    public ResponseEntity<Sprint> addDocumentSprint(@RequestBody Sprint sprint,@PathVariable long docId){
        Document doc = this.documentService.getDocumentById(docId);

        Sprint updatedSprint = this.documentService.generateSprint(doc, sprint);

        return ResponseEntity.ok(updatedSprint);
    }

    @PostMapping("/add/user-stories/{sprintId}")
    public ResponseEntity<List<UserStory>> saveStories(@RequestBody List<UserStory> stories, @PathVariable long sprintId){

        Sprint sprint = this.documentService.getSprint(sprintId);

        List<UserStory> updatedStories = this.documentService.saveUserStories(sprint, stories);
        return ResponseEntity.ok(updatedStories);
    }
    @GetMapping("/delete/{docId}")
    public ResponseEntity<Boolean> deleteDocument(@PathVariable long docId){
        this.documentService.deleteDocument(docId);
        return ResponseEntity.ok(true);
    }
}
