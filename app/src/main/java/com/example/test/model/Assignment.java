package com.example.test.model;

public class Assignment {
    private String title;
    private String description;
    private String dueDate;
    private String fileUrl;

    public Assignment() {
    }

    public Assignment(String title, String description, String dueDate, String fileUrl) {
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
        this.fileUrl = fileUrl;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDueDate() {
        return dueDate;
    }

    public void setDueDate(String dueDate) {
        this.dueDate = dueDate;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }
}