package com.portfolio.board.entity;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class FileEntity {
    private Long id;
    private String originalName;
    private String savedName;
    private String filePath;
    private Long postId;
    private LocalDateTime createdAt;
}