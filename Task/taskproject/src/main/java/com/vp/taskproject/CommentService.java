package com.vp.taskproject;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentService {
    private final CommentRepository commentRepository;

    public CommentService(CommentRepository commentRepository) {
        this.commentRepository = commentRepository;
    }

    public int addComment(Comment comment) {
        return commentRepository.save(comment);
    }

    public List<Comment> getCommentsForIdea(int ideaId) {
        return commentRepository.findByIdeaId(ideaId);
    }

    public int removeComment(int commentId) {
        return commentRepository.deleteById(commentId);
    }
}

