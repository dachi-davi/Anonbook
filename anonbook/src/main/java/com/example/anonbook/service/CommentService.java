package com.example.anonbook.service;

import com.example.anonbook.dto.CreateCommentDto;
import com.example.anonbook.entity.Comment;
import com.example.anonbook.entity.Post;
import com.example.anonbook.repository.CommentRepository;
import org.springframework.stereotype.Service;

@Service
public class CommentService {

    private final CommentRepository commentRepository;
    private final PostService postService;

    public CommentService(CommentRepository commentRepository, PostService postService) {
        this.commentRepository = commentRepository;
        this.postService = postService;
    }

    public void addComment(CreateCommentDto dto) {
        Post post = postService.getPostById(dto.getPostId());
        Comment comment = new Comment();
        comment.setContent(dto.getContent());
        comment.setPost(post);
        commentRepository.save(comment);
    }
}
