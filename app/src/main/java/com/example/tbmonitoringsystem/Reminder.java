package com.example.tbmonitoringsystem;

public class Reminder {
    private String title;
    private String description;
    private String date;

    // No-argument constructor (required by Firebase)
    public Reminder() {
    }

    // Constructor with arguments
    public Reminder(String title, String description, String date) {
        this.title = title;
        this.description = description;
        this.date = date;
    }

    // Getters and setters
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

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }
}
