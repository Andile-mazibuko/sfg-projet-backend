package com.agilesync.AgileSync.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "user_stories")
public class UserStory {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "user_role", nullable = false)
    private String role;

    @Column(name = "feature", nullable = false)
    private String feature;

    @Column(name = "user_story", nullable = false)
    private String userStory;

    @ManyToOne
    @JoinColumn(name = "sprint_id")
    @JsonIgnore
    private Sprint sprint;

    @OneToMany( cascade = CascadeType.ALL, mappedBy = "userStory")
    private List<TestCase> testCases;

    public UserStory() {
    }

    public UserStory(Sprint sprint, String userStory, String feature, String role, List<TestCase> testCases) {
        this.sprint = sprint;
        this.userStory = userStory;
        this.feature = feature;
        this.role = role;
        this.testCases = testCases;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public long getId() {
        return id;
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

    public Sprint getSprint() {
        return sprint;
    }

    public void setSprint(Sprint sprint) {
        this.sprint = sprint;
    }

    public List<TestCase> getTestCases() {
        return testCases;
    }

    public void setTestCases(List<TestCase> testCases) {
        this.testCases = testCases;
    }

}
