package com.cqupt.service.Impl;


import com.cqupt.entity.Comment;
import com.cqupt.mapper.BaseMapper;
import com.cqupt.mapper.CommentMapper;
import com.cqupt.service.CommentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl extends BaseServiceImpl<Comment> implements CommentService {

    private static final Logger logger= LoggerFactory.getLogger(BaseServiceImpl.class);

    @Autowired
    private CommentMapper commentMapper;

    @Override
    protected BaseMapper<Comment> getMapper() {
        return this.commentMapper;
    }

    public boolean updateComment(Integer id){
        boolean flag=false;
        try {
            commentMapper.updateComment(id);
            flag=true;
        } catch (Exception e) {
            logger.error("更新"+"失败!原因是:",e);
        }
        return flag;
    }

    public List<Comment> find(Integer eId){
        return commentMapper.find(eId);
    }
}
