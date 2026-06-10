package com.portfolio.board.mapper;

import com.portfolio.board.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper {
    void insert(User user);
    User findByUsername(String username);
    User findById(Long id);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);
}