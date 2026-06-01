package com.example.anonbook.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class CreatePostDto {
    private String content;
    private MultipartFile image;
}