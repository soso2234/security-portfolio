package com.portfolio.board.service;

import com.portfolio.board.dto.PostDto;
import com.portfolio.board.entity.Post;
import com.portfolio.board.mapper.PostMapper;
import com.portfolio.board.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostMapper postMapper;
    private final UserMapper userMapper;

    public PostDto.Response create(PostDto.CreateRequest request, String username) {
        Long userId = userMapper.findByUsername(username).getId();

        Post post = new Post();
        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        post.setUserId(userId);

        postMapper.insert(post);
        return toResponse(postMapper.findById(post.getId()));
    }

    public List<PostDto.Response> findAll() {
        return postMapper.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public PostDto.Response findById(Long id) {
        Post post = postMapper.findById(id);
        if (post == null) {
            throw new IllegalArgumentException("게시글을 찾을 수 없습니다.");
        }
        postMapper.increaseViewCount(id);
        return toResponse(post);
    }

    public List<PostDto.Response> search(String keyword) {
        return postMapper.searchByKeyword(keyword).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    // ⚠️ Broken Access Control 취약 버전 - 작성자 검증 없음
    public PostDto.Response update(Long id, PostDto.UpdateRequest request) {
        Post post = postMapper.findById(id);
        if (post == null) {
            throw new IllegalArgumentException("게시글을 찾을 수 없습니다.");
        }

        post.setTitle(request.getTitle());
        post.setContent(request.getContent());
        postMapper.update(post);
        return toResponse(postMapper.findById(id));
    }

    // ⚠️ Broken Access Control 취약 버전 - 작성자 검증 없음
    public void delete(Long id) {
        Post post = postMapper.findById(id);
        if (post == null) {
            throw new IllegalArgumentException("게시글을 찾을 수 없습니다.");
        }
        postMapper.delete(id);
    }

    private PostDto.Response toResponse(Post post) {
        return new PostDto.Response(
                post.getId(),
                post.getTitle(),
                post.getContent(),
                post.getUsername(),
                post.getViewCount(),
                post.getCreatedAt(),
                post.getUpdatedAt()
        );
    }
}