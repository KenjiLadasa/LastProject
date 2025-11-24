package com.main.taskflow;

public class Task {

    private String title;
    private String description;
    private String month;
    private int day;
    private int year;

    public Task(String title, String description, String month, int day, int year) {
        this.title = title;
        this.description = description;
        this.month = month;
        this.day = day;
        this.year = year;
    }

    // ---------- Getters ----------
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getMonth() { return month; }
    public int getDay() { return day; }
    public int getYear() { return year; }

    // ---------- Setters ----------
    public void setTitle(String title) { this.title = title; }
    public void setDescription(String description) { this.description = description; }
    public void setMonth(String month) { this.month = month; }
    public void setDay(int day) { this.day = day; }
    public void setYear(int year) { this.year = year; }

    // ---------- Utility ----------
    public String getFormattedDate() {
        return month + " " + day + ", " + year;
    }
}
