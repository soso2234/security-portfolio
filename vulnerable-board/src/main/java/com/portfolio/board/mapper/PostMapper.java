package com.portfolio.board.mapper;

import com.portfolio.board.entity.Post;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface PostMapper {
    void insert(Post post);
    Post findById(Long id);
    List<Post> findAll();
    List<Post> searchByKeyword(String keyword);
    void update(Post post);
    void delete(Long id);
    void increaseViewCount(Long id);
}