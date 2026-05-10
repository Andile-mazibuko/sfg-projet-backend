package com.agilesync.AgileSync.dto;

import java.time.LocalDateTime;

public class DocumentResponse {
    private long id;
    private String fileName;
    private String status;
    private LocalDateTime uploadDate;
    private String userName;

    public DocumentResponse() {
    }

    public DocumentResponse(long id, String fileName, String status, LocalDateTime uploadDate, String userName) {
        this.id = id;
        this.fileName = fileName;
        this.status = status;
        this.uploadDate = uploadDate;
        this.userName = userName;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getUploadDate() {
        return uploadDate;
    }

    public void setUploadDate(LocalDateTime uploadDate) {
        this.uploadDate = uploadDate;
    }

    public String getUserName() {

        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}