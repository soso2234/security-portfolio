package com.portfolio.board.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class Post {
    private Long id;
    private String title;
    private String content;
    private Long userId;
    private String username;
    private int viewCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}