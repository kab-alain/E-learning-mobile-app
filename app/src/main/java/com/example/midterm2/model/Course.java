package com.example.midterm2.model;

public class Course {
    private String id;
    private String title;
    private String code;
    private int credits;

    public Course() {}

    public Course(String id, String title, String code, int credits) {
        this.id = id;
        this.title = title;
        this.code = code;
        this.credits = credits;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    @Override
    public String toString() {
        return id + " - " + title + " (" + code + ")";
    }
}