package com.example.hnk24_lenhatlinh_session10.model.entity;

import java.time.LocalDate;

public class TaskItem {
    private String id;
    private String title;
    private LocalDate dateline;
    private String priority;

    public TaskItem(String id, String title, LocalDate dateline, String priority) {
        this.id = id;
        this.title = title;
        this.dateline = dateline;
        this.priority = priority;
    }

    public TaskItem() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getDateline() {
        return dateline;
    }

    public void setDateline(LocalDate dateline) {
        this.dateline = dateline;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
