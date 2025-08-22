package com.cqupt.mapper;

import com.cqupt.entity.Comment;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CommentMapper extends BaseMapper<Comment>{
    void updateComment(Integer id);

    List<Comment> find(Integer eId);
}
