package com.portfolio.board.controller;

import com.portfolio.board.service.FileService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/files")
@RequiredArgsConstructor
public class FileController {

    private final FileService fileService;

    @PostMapping("/upload")
    public ResponseEntity<?> upload(
            @RequestParam("file") MultipartFile file,
            @RequestParam("postId") Long postId,
            Authentication authentication) {
        return ResponseEntity.ok(fileService.upload(file, postId));
    }

    // ⚠️ Directory Traversal 취약 버전 - 파일명 검증 없음
    @GetMapping("/download")
    public ResponseEntity<?> download(@RequestParam String filename) {
        return fileService.download(filename);
    }
}