package com.portfolio.board.mapper;

import com.portfolio.board.entity.FileEntity;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface FileMapper {
    void insert(FileEntity fileEntity);
    List<FileEntity> findByPostId(Long postId);
}