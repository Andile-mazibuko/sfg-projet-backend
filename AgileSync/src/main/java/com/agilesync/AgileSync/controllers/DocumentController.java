package com.agilesync.AgileSync.controllers;

import com.agilesync.AgileSync.dto.DocumentResponse;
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

    @PostMapping(value = "/upload",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public Map<String, Object> upload(@RequestParam("id") Long id, @RequestParam("file") MultipartFile file ){

        Map<String, Object> response = new HashMap<>();
        try{
            List<DocumentResponse> docs = this.documentService.upload(id,file);
            response.put("status", 200);
            response.put("document", docs);


        } catch (Exception e) {
            response.put("status", 500);
            response.put("error",e.getMessage());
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
}
