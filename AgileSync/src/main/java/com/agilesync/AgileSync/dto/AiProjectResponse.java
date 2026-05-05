package com.agilesync.AgileSync.dto;

import com.agilesync.AgileSync.model.Sprint;

import java.util.List;

public class AiProjectResponse {
    private String project;
    private List<Sprint> sprints;

    public AiProjectResponse() {

    }
    public AiProjectResponse(String project, List<Sprint> sprints) {
        this.project = project;
        this.sprints = sprints;
    }


    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public List<Sprint> getSprints() {
        return sprints;
    }

    public void setSprints(List<Sprint> sprints) {
        this.sprints = sprints;
    }
}
