package com.agilesync.AgileSync.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "test_cases")
public class TestCase {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "test_case_id",nullable = false)
    private String testId;

    @Column(name = "description", nullable = false)
    private String description;

    @OneToMany( cascade = CascadeType.ALL, mappedBy = "testCase")
    private List<TestStep> steps;

    @Column(name = "exp_results")
    private String expectedResults;

    @Column(name = "act_results")
    private String actualResults;

    @Column(name = "status")
    private String status;

    @ManyToOne
    @JoinColumn( name = "feature_id")
    @JsonIgnore
    private UserStory userStory;

    public TestCase() {
    }

    public TestCase(String testId, String description, List<TestStep> steps, String expectedResults, String actualResults, String status, UserStory userStory) {
        this.testId = testId;
        this.description = description;
        this.steps = steps;
        this.expectedResults = expectedResults;
        this.actualResults = actualResults;
        this.status = status;
        this.userStory = userStory;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTestId() {
        return testId;
    }

    public void setTestId(String testId) {
        this.testId = testId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<TestStep> getSteps() {
        return steps;
    }

    public void setSteps(List<TestStep> steps) {
        this.steps = steps;
    }

    public String getExpectedResults() {
        return expectedResults;
    }

    public void setExpectedResults(String expectedResults) {
        this.expectedResults = expectedResults;
    }

    public String getActualResults() {
        return actualResults;
    }

    public void setActualResults(String actualResults) {
        this.actualResults = actualResults;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public UserStory getUserStory() {
        return userStory;
    }

    public void setUserStory(UserStory userStory) {
        this.userStory = userStory;
    }
}
