package com.agilesync.AgileSync.dto;

public class CreateAccount extends LoginRequest{
    private String fullName, role;

    public CreateAccount() {}
    public CreateAccount(String email, String password,String fullName, String role) {
        super(email, password);
        this.fullName = fullName;
        this.role = role;
    }

    public String getFullName() {
        return fullName;
    }

    public String getRole() {
        return role;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
