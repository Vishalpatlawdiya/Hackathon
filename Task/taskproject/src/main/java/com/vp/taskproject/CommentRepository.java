package com.vp.taskproject;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

@Repository
public class CommentRepository {

    private final JdbcTemplate jdbcTemplate;

    public CommentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // RowMapper for Comment
    private static final class CommentRowMapper implements RowMapper<Comment> {
        @Override
        public Comment mapRow(ResultSet rs, int rowNum) throws SQLException {
            Comment comment = new Comment();
            comment.setId(rs.getInt("id"));
            comment.setIdeaId(rs.getInt("idea_id"));
            comment.setUserId(rs.getInt("user_id"));
            comment.setCommentText(rs.getString("comment_text"));
            comment.setCreatedAt(rs.getTimestamp("created_at"));
            return comment;
        }
    }

    // Create Comment
    public int save(Comment comment) {
        String sql = "INSERT INTO comments (idea_id, user_id, comment_text, created_at) VALUES (?, ?, ?, ?)";
        return jdbcTemplate.update(sql,
                comment.getIdeaId(),
                comment.getUserId(),
                comment.getCommentText(),
                comment.getCreatedAt() != null ? comment.getCreatedAt() : new Timestamp(System.currentTimeMillis()));
    }

    // Get comments by ideaId
    public List<Comment> findByIdeaId(int ideaId) {
        String sql = "SELECT * FROM comments WHERE idea_id = ?";
        return jdbcTemplate.query(sql, new CommentRowMapper(), ideaId);
    }

    // Delete comment by id
    public int deleteById(int id) {
        String sql = "DELETE FROM comments WHERE id = ?";
        return jdbcTemplate.update(sql, id);
    }
}

