package com.agilesync.AgileSync.dto;

import java.util.List;

public class AiSprintResponse {
    private int order;
    private String priority;
    private String name;
    private int durationDays;
    private List<AiUserStoryResponse> stories;

    public AiSprintResponse() {
    }

    public AiSprintResponse(int order, String priority, String name, int durationDays, List<AiUserStoryResponse> stories) {
        this.order = order;
        this.priority = priority;
        this.name = name;
        this.durationDays = durationDays;
        this.stories = stories;
    }

    public int getOrder() {
        return order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public void setDurationDays(int durationDays) {
        this.durationDays = durationDays;
    }

    public List<AiUserStoryResponse> getStories() {
        return stories;
    }

    public void setStories(List<AiUserStoryResponse> stories) {
        this.stories = stories;
    }
}