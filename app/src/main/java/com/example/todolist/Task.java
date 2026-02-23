package com.example.todolist;

public class Task {
    private long id;
    private String title;
    private String description;
    private boolean isCompleted;

    // Пустой конструктор для Gson
    public Task() {
    }

    public Task(long id, String title, String description, boolean isCompleted) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isCompleted = isCompleted;
    }

    public Task(String title, String description, boolean isCompleted) {
        this.id = System.currentTimeMillis();
        this.title = title;
        this.description = description;
        this.isCompleted = isCompleted;
    }

    // Геттеры и сеттеры
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}