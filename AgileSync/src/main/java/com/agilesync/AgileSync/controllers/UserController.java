package com.agilesync.AgileSync.controllers;

import com.agilesync.AgileSync.dto.LoginRequest;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @PostMapping("login")
    public Map<String, String> login(@RequestBody LoginRequest requestBody){
        System.out.println( "User body: " + requestBody.getPassword());
        return null;
    }
    @PostMapping("create-account")
    public Map<String, String> createAccount(@RequestBody LoginRequest requestBody){
        System.out.println( "User body: " + requestBody.getPassword());
        return null;
    }
}
