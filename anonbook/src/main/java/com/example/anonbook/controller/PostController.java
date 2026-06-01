package com.example.anonbook.controller;

import com.example.anonbook.dto.CreatePostDto;
import com.example.anonbook.service.PostService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/")
public class PostController {

    private final PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @GetMapping
    public String viewIndexPage(Model model) {
        model.addAttribute("posts", postService.getAllPosts());
        return "index";
    }

    @PostMapping("/post")
    public String createPost(@ModelAttribute CreatePostDto createPostDto) {
        postService.createPost(createPostDto);
        return "redirect:/";
    }

    @GetMapping("/post/{id}")
    public String viewPostPage(@PathVariable Long id, Model model) {
        model.addAttribute("post", postService.getPostById(id));
        return "post";
    }
}
