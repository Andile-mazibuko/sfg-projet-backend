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
    public void createUser(User user)throws NoSuchAlgorithmException{
        // hash password first

        user.setPassword(this.hashPassword(user.getPassword()));
        this.userRepository.save(user);
        System.out.println("User created");
    }
    public User logIn(LoginRequest request)throws Exception{
        User user = this.userRepository.findByEmail(request.getEmail());
        if(user == null){
            throw new RuntimeException("User not found");
        }

        if(!user.getPassword().equals(this.hashPassword(request.getPassword()))){
            throw new RuntimeException("Incorrect password");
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
