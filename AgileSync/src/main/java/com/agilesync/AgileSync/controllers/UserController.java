package com.agilesync.AgileSync.controllers;

import com.agilesync.AgileSync.dto.CreateAccount;
import com.agilesync.AgileSync.dto.LoginRequest;
import com.agilesync.AgileSync.model.User;
import com.agilesync.AgileSync.services.DocumentService;
import com.agilesync.AgileSync.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private DocumentService documentService;

    @PostMapping("login")
    public Map<String, Object> login(@RequestBody LoginRequest requestBody){
        Map<String, Object> resp = new HashMap<>();
        try{
            User user = this.userService.logIn(requestBody);
            resp.put("status", 200);
            resp.put("user",user);
            resp.put("documents",documentService.getUserDocuments(user.getId()));
        }catch (Exception e){
            resp.put("status", 500);
            resp.put("error",e.getMessage());
        }
        System.out.println( "User body: " + requestBody.getPassword());
        return resp;
    }
    @PostMapping("create-account")
    public Map<String, Object> createAccount(@RequestBody CreateAccount requestBody){

        Map<String,Object> resp = new HashMap<>();

        try{

            User user = new User(requestBody.getEmail(), requestBody.getFullName(), requestBody.getRole(), requestBody.getPassword());
            User createdUser = this.userService.createUser(user);

            resp.put("status",200);
            resp.put("user",createdUser);
        }
        catch (Exception e){
            resp.put("status",500);
            resp.put("error",e.getMessage());
        }
        return resp;
    }
}
