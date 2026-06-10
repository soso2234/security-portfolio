package com.portfolio.board.mapper;

import com.portfolio.board.entity.Comment;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface CommentMapper {
    void insert(Comment comment);
    List<Comment> findByPostId(Long postId);
    void delete(Long id);
}