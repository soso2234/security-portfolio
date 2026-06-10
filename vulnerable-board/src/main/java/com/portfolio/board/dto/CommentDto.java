package com.portfolio.board.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class CommentDto {

    @Getter @Setter @NoArgsConstructor
    public static class CreateRequest {
        @NotBlank(message = "댓글 내용을 입력해주세요")
        @Size(max = 500, message = "댓글은 500자 이하여야 합니다")
        private String content;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor
    public static class Response {
        private Long id;
        private String content;
        private String username;
        private Long postId;
        private LocalDateTime createdAt;
    }
}