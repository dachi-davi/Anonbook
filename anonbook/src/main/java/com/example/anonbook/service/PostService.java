package com.example.anonbook.service;

import com.example.anonbook.dto.CreatePostDto;
import com.example.anonbook.entity.Post;
import com.example.anonbook.repository.PostRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
public class PostService {

    private final PostRepository postRepository;
    private final Path rootLocation;

    public PostService(PostRepository postRepository, @Value("${file.upload-dir}") String uploadDir) {
        this.postRepository = postRepository;
        this.rootLocation = Paths.get(uploadDir);
        try {
            Files.createDirectories(rootLocation);
        } catch (IOException e) {
            throw new RuntimeException("Could not initialize folder for upload!");
        }
    }

    public void createPost(CreatePostDto dto) {
        Post post = new Post();
        post.setContent(dto.getContent());

        if (dto.getImage() != null && !dto.getImage().isEmpty()) {
            try {
                String filename = UUID.randomUUID().toString() + "_" + dto.getImage().getOriginalFilename();
                Files.copy(dto.getImage().getInputStream(), this.rootLocation.resolve(filename));
                post.setImagePath("/uploads/" + filename);
            } catch (IOException e) {
                throw new RuntimeException("Failed to store file.", e);
            }
        }
        postRepository.save(post);
    }

    public List<Post> getAllPosts() {
        return postRepository.findAllByOrderByCreatedAtDesc();
    }

    public Post getPostById(Long id) {
        return postRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Invalid post Id:" + id));
    }
}