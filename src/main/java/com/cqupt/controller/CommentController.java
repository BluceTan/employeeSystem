package com.cqupt.controller;



import com.cqupt.entity.Comment;
import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private CommentService commentService;

    @PostMapping("/insert")
    public Result<Comment> insert(@RequestBody Comment comment){
        comment.setCommentTime(LocalDateTime.now());
        boolean result = commentService.insert(comment);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @GetMapping("/findAll")
    public Result<List<Comment>> findAll(){
        List<Comment> result = commentService.findAll();
        return new Result<List<Comment>>(ResultCode.SUCCESS,result);
    }

    @PostMapping("/update")
    public Result<Comment> update(Integer Id){
        boolean result = commentService.updateComment(Id);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("find")
    public Result<List<Comment>> find(Integer eId){
        List<Comment> result = commentService.find(eId);
        Collections.reverse(result);
        return new Result<List<Comment>>(ResultCode.SUCCESS,result);
    }

    @PostMapping("/delete")
    public Result<Comment> delete(Integer id){
        boolean result = commentService.deleteByPrimaryKey(id);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

}
