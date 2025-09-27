package com.vp.taskproject;

import java.sql.Timestamp;

public class Idea {
    private int id;
    private int userId;
    private String title;
    private String description;
    private int upvotes;
    private int commentCount;
    private Timestamp createdAt;

    // Default constructor
    public Idea() {
    }

    // Parameterized constructor
    public Idea(int id, int userId, String title, String description, int upvotes, int commentCount, Timestamp createdAt) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.description = description;
        this.upvotes = upvotes;
        this.commentCount = commentCount;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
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

    public int getUpvotes() {
        return upvotes;
    }

    public void setUpvotes(int upvotes) {
        this.upvotes = upvotes;
    }

    public int getCommentCount() {
        return commentCount;
    }

    public void setCommentCount(int commentCount) {
        this.commentCount = commentCount;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}