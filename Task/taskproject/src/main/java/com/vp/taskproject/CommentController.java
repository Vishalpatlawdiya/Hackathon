package com.vp.taskproject;

import org.springframework.web.bind.annotation.*;

import java.sql.Timestamp;
import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    // Add comment
    @PostMapping
    public String addComment(@RequestBody Comment comment) {
        // Add current timestamp if not present
        if (comment.getCreatedAt() == null) {
            comment.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        }
        int rows = commentService.addComment(comment);
        return rows == 1 ? "Comment added successfully" : "Failed to add comment";
    }

    // Get comments by ideaId
    @GetMapping("/idea/{ideaId}")
    public List<Comment> getCommentsByIdea(@PathVariable int ideaId) {
        return commentService.getCommentsForIdea(ideaId);
    }

    // Delete comment by id
    @DeleteMapping("/{id}")
    public String deleteComment(@PathVariable int id) {
        int rows = commentService.removeComment(id);
        return rows == 1 ? "Comment deleted" : "Comment not found";
    }
}
