package com.vp.taskproject;

import java.sql.Timestamp;

public class Comment {
    private int id;
    private int ideaId;
    private int userId;
    private String commentText;
    private Timestamp createdAt;

    // Default constructor
    public Comment() {
    }

    // Parameterized constructor
    public Comment(int id, int ideaId, int userId, String commentText, Timestamp createdAt) {
        this.id = id;
        this.ideaId = ideaId;
        this.userId = userId;
        this.commentText = commentText;
        this.createdAt = createdAt;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdeaId() {
        return ideaId;
    }

    public void setIdeaId(int ideaId) {
        this.ideaId = ideaId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
}
