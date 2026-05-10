package com.agilesync.AgileSync.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "test_steps")
public class TestStep {

    @Id
    @GeneratedValue( strategy = GenerationType.AUTO)
    private long id;

    @Column( name = "test_order")
    private int testOrder;

    @Column( name = "test_step")
    private String description;

    @ManyToOne
    @JoinColumn(name = "test_case_id")
    @JsonIgnore
    private TestCase testCase;

    public TestStep() {
    }

    public TestStep(int testOrder, String description, TestCase testCase) {
        this.testOrder = testOrder;
        this.description = description;
        this.testCase = testCase;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getTestOrder() {
        return testOrder;
    }

    public void setTestOrder(int testOrder) {
        this.testOrder = testOrder;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public TestCase getTestCase() {
        return testCase;
    }

    public void setTestCase(TestCase testCase) {
        this.testCase = testCase;
    }
}
