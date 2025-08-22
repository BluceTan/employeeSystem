package com.cqupt.controller;

import com.cqupt.common.JwtTokenUtils;
import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.entity.User;
import com.cqupt.service.EmpBrService;
import com.cqupt.service.ResumeService;
import com.cqupt.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/**
 * Title: UserController
 * Description:
 * 用户控制层
 * Version:1.0.0
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private ResumeService resumeService;
    @Autowired
    private EmpBrService empBrService;
    @Autowired
    private JwtTokenUtils jwtTokenUtils;

    /**
     * mybatis登录
     *
     * @param user
     * @return
     **/
    @PostMapping (value = "/login")
    public  Result<User> login(User user) {
        User user_result = userService.findByUsernameAndPassword(user);
        if (user_result != null) {
            user_result.setToken(jwtTokenUtils.genToken(user_result.getId(),user_result.getPassword()));
            return new Result<>(ResultCode.SUCCESS, user_result);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/register")
    public  Result<User> register(User user) {
        User u = userService.findByEntity(user);
        if (u==null) {
            userService.insert(user);
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @GetMapping ("/findEmployer")
    public Result<List<User>> findEmployer(){
        List<User> employer = userService.findEmployerAll();
        return new Result<List<User>>(ResultCode.SUCCESS,employer);
    }

    @GetMapping("/findStudent")
    public Result<List<User>> findStudent(){
        List<User> student = userService.findStudentAll();
        return new Result<List<User>>(ResultCode.SUCCESS,student);
    }

    @PostMapping("/deleteStudent")
    public Result<User> deleteStudent(int id){
        boolean u=userService.deleteStudent(id);
        resumeService.deleteByPrimaryKey(id);
        if (u) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/deleteEmployer")
    public Result<User> deleteEmployer(String name){
        boolean u=userService.deleteEmployer(name);
        empBrService.deleteName(name);
        if (u) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }
}