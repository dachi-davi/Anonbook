package com.example.anonbook.controller;

import com.example.anonbook.dto.CreateCommentDto;
import com.example.anonbook.service.CommentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/comment")
public class CommentController {

    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping
    public String createComment(CreateCommentDto createCommentDto) {
        commentService.addComment(createCommentDto);
        return "redirect:/post/" + createCommentDto.getPostId();
    }
}
