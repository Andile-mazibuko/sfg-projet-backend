package com.agilesync.AgileSync.dto;

import org.springframework.web.multipart.MultipartFile;

public class DocUpload {
    private long id;
    private MultipartFile file;

    public DocUpload(long id, MultipartFile file) {
        this.id = id;
        this.file = file;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }
}
