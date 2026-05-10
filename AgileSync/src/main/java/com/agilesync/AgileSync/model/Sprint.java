package com.agilesync.AgileSync.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "sprints")
public class Sprint {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "sprint_name")
    private String name;

    @Column(name = "sprint_duration")
    private int durationDays;

    @OneToMany(mappedBy = "sprint", cascade = CascadeType.ALL)
    private List<UserStory> stories;

    @Column(name = "priority")
    private String priority;

    @Column(name = "sprint_order")
    private int order;

    @ManyToOne
    @JoinColumn(name = "doc_id")
    @JsonIgnore
    private Document doc;

    public Sprint() {
    }

    public Sprint(String name, int durationDays, List<UserStory> stories, String priority, int order, Document doc) {
        this.name = name;
        this.durationDays = durationDays;
        this.stories = stories;
        this.priority = priority;
        this.order = order;
        this.doc = doc;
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

    public List<UserStory> getStories() {
        return stories;
    }

    public void setStories(List<UserStory> stories) {
        this.stories = stories;
    }

    public long getId() {
        return id;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public int getOrder() {
        return order;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public Document getDoc() {
        return doc;
    }

    public void setDoc(Document doc) {
        this.doc = doc;
    }
}
