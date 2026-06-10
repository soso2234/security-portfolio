package com.portfolio.board.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class Comment {
    private Long id;
    private String content;
    private Long userId;
    private Long postId;
    private String username;
    private LocalDateTime createdAt;
}