package com.agilesync.AgileSync.services;

import com.agilesync.AgileSync.dto.LoginRequest;
import com.agilesync.AgileSync.model.User;
import com.agilesync.AgileSync.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User createUser(User user)throws Exception{
        // emails are not case sensetive
        user.setEmail(user.getEmail().toLowerCase());
        User searchUser = this.userRepository.findByEmail(user.getEmail());
        if(searchUser != null){
            throw new RuntimeException("User already exists with this email ");
        }
        user.setPassword(this.hashPassword(user.getPassword()));
        return this.userRepository.save(user);
    }
    public User logIn(LoginRequest request)throws Exception{
        User user = this.userRepository.findByEmail(request.getEmail().toLowerCase());
        if(user == null){
            throw new RuntimeException("Incorrect credentials");
        }

        if(!user.getPassword().equals(this.hashPassword(request.getPassword()))){
            throw new RuntimeException("Incorrect credentials");
        }

        return user;

    }

    /*
     * Helper to hash passwords before they are stored on the database
     */
    private String hashPassword(String password) throws NoSuchAlgorithmException {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] bytes = md.digest(password.getBytes());

        StringBuilder sb = new StringBuilder();

        for(byte b : bytes){
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }
}
