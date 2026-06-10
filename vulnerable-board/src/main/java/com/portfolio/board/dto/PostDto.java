package com.portfolio.board.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class PostDto {

    @Getter @Setter @NoArgsConstructor
    public static class CreateRequest {
        @NotBlank(message = "제목을 입력해주세요")
        @Size(max = 200, message = "제목은 200자 이하여야 합니다")
        private String title;

        @NotBlank(message = "내용을 입력해주세요")
        private String content;
    }

    @Getter @Setter @NoArgsConstructor
    public static class UpdateRequest {
        @NotBlank(message = "제목을 입력해주세요")
        @Size(max = 200, message = "제목은 200자 이하여야 합니다")
        private String title;

        @NotBlank(message = "내용을 입력해주세요")
        private String content;
    }

    @Getter @Setter @NoArgsConstructor @AllArgsConstructor
    public static class Response {
        private Long id;
        private String title;
        private String content;
        private String username;
        private int viewCount;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
    }
}