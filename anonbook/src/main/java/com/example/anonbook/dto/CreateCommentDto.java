package com.example.anonbook.dto;

import lombok.Data;

@Data
public class CreateCommentDto {
    private Long postId;
    private String content;
}