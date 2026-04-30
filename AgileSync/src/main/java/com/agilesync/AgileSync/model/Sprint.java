package com.agilesync.AgileSync.model;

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

    @OneToMany(mappedBy = "sprint")
    private List<UserStory> stories;

    public Sprint(String name, int durationDays, List<UserStory> stories) {
        this.name = name;
        this.durationDays = durationDays;
        this.stories = stories;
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


}
