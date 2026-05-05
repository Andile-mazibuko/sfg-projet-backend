package com.agilesync.AgileSync.dto;

public class AiUserStoryResponse {
    private String role;
    private String feature;
    private String userStory;

    public AiUserStoryResponse() {
    }

    public AiUserStoryResponse(String userStory, String feature, String role) {
        this.userStory = userStory;
        this.feature = feature;
        this.role = role;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getFeature() {
        return feature;
    }

    public void setFeature(String feature) {
        this.feature = feature;
    }

    public String getUserStory() {
        return userStory;
    }

    public void setUserStory(String userStory) {
        this.userStory = userStory;
    }
}
