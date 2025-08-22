package com.cqupt.service;


import com.cqupt.entity.Comment;

import java.util.List;

public interface CommentService extends BaseService<Comment>{
    boolean updateComment(Integer id);
    List<Comment> find(Integer eId);
}
