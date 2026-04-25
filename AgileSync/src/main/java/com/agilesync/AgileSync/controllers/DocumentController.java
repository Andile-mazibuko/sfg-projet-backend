package com.agilesync.AgileSync.controllers;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/doc")
public class DocumentController {

    @PostMapping("upload")
    public Map<String, Object> uploadDoc(@RequestBody MultipartFile uploadedFile){

        System.out.println("uploaded File: "+uploadedFile);

        Map<String, Object> respose = new HashMap<>();
        respose.put("code", 200);
        respose.put("status", "Success");


        return respose;
    }
}
