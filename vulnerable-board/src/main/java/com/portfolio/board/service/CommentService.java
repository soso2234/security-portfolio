package com.portfolio.board.service;

import com.portfolio.board.dto.CommentDto;
import com.portfolio.board.entity.Comment;
import com.portfolio.board.mapper.CommentMapper;
import com.portfolio.board.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CommentService {

    private final CommentMapper commentMapper;
    private final UserMapper userMapper;

    // ⚠️ XSS 취약 버전 - 입력값 그대로 저장
    public CommentDto.Response create(Long postId, CommentDto.CreateRequest request, String username) {
        Long userId = userMapper.findByUsername(username).getId();

        Comment comment = new Comment();
        comment.setContent(request.getContent());
        comment.setUserId(userId);
        comment.setPostId(postId);

        commentMapper.insert(comment);

        Comment saved = commentMapper.findByPostId(postId).stream()
                .filter(c -> c.getUserId().equals(userId))
                .reduce((first, second) -> second)
                .orElseThrow();

        return toResponse(saved);
    }

    public List<CommentDto.Response> findByPostId(Long postId) {
        return commentMapper.findByPostId(postId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private CommentDto.Response toResponse(Comment comment) {
        return new CommentDto.Response(
                comment.getId(),
                comment.getContent(),
                comment.getUsername(),
                comment.getPostId(),
                comment.getCreatedAt()
        );
    }
}