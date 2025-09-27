package com.vp.taskproject;

import com.vp.taskproject.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class IdeaRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Idea> findAll() {
        String sql = "SELECT * FROM ideas ORDER BY created_at DESC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            Idea idea = new Idea();
            idea.setId(rs.getInt("id"));
            idea.setUserId(rs.getInt("user_id"));
            idea.setTitle(rs.getString("title"));
            idea.setDescription(rs.getString("description"));
            idea.setUpvotes(rs.getInt("upvotes"));
            idea.setCommentCount(rs.getInt("comment_count"));
            idea.setCreatedAt(rs.getTimestamp("created_at"));
            return idea;
        });
    }

    public Idea findMostDiscussed() {
        String sql = "SELECT * FROM ideas ORDER BY (upvotes + comment_count) DESC LIMIT 1";
        return jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
            Idea idea = new Idea();
            idea.setId(rs.getInt("id"));
            idea.setUserId(rs.getInt("user_id"));
            idea.setTitle(rs.getString("title"));
            idea.setDescription(rs.getString("description"));
            idea.setUpvotes(rs.getInt("upvotes"));
            idea.setCommentCount(rs.getInt("comment_count"));
            idea.setCreatedAt(rs.getTimestamp("created_at"));
            return idea;
        });
    }

    public void save(Idea idea) {
        String sql = "INSERT INTO ideas (user_id, title, description) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, idea.getUserId(), idea.getTitle(), idea.getDescription());
    }

    public void upvote(int ideaId) {
        String sql = "UPDATE ideas SET upvotes = upvotes + 1 WHERE id = ?";
        jdbcTemplate.update(sql, ideaId);
    }

    public void incrementCommentCount(int ideaId) {
        String sql = "UPDATE ideas SET comment_count = comment_count + 1 WHERE id = ?";
        jdbcTemplate.update(sql, ideaId);
    }
}
