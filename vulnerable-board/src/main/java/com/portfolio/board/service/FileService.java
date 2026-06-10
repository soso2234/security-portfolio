package com.portfolio.board.service;

import com.portfolio.board.entity.FileEntity;
import com.portfolio.board.mapper.FileMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
@RequiredArgsConstructor
public class FileService {

    @Value("${file.upload-dir}")
    private String uploadDir;

    private final FileMapper fileMapper;

    // ⚠️ Insecure File Upload 취약 버전
    // - 확장자 검증 없음
    // - 파일명 그대로 저장
    public FileEntity upload(MultipartFile file, Long postId) {
        try {
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            String originalName = file.getOriginalFilename();
            String filePath = uploadDir + "/" + originalName;

            file.transferTo(new File(filePath));

            FileEntity fileEntity = new FileEntity();
            fileEntity.setOriginalName(originalName);
            fileEntity.setSavedName(originalName);
            fileEntity.setFilePath(filePath);
            fileEntity.setPostId(postId);

            fileMapper.insert(fileEntity);
            return fileEntity;

        } catch (IOException e) {
            throw new RuntimeException("파일 업로드에 실패했습니다.", e);
        }
    }

    // ⚠️ Directory Traversal 취약 버전
    // - 파일명 검증 없음
    // - 경로 조작 허용
    public ResponseEntity<?> download(String filename) {
        try {
            String filePath = uploadDir + "/" + filename;
            File file = new File(filePath);

            if (!file.exists()) {
                return ResponseEntity.notFound().build();
            }

            InputStreamResource resource = new InputStreamResource(new FileInputStream(file));

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + filename + "\"")
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .contentLength(file.length())
                    .body(resource);

        } catch (IOException e) {
            throw new RuntimeException("파일 다운로드에 실패했습니다.", e);
        }
    }
}