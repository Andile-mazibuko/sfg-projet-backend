package com.agilesync.AgileSync.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table( name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "user_name")
    private String userName;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "user_role", nullable = false)
    private String role;

    @Column(name = "password",nullable = false)
    private String password;

    public User() {
    }

    public User(String email, String userName, String role, String password) {
        this.password = password;
        this.role = role;
        this.email = email;
        this.userName = userName;
    }

    public long getId() {
        return id;
    }


    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }


}
