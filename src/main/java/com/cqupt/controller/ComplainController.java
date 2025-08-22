package com.cqupt.controller;



import com.cqupt.entity.Comment;
import com.cqupt.entity.Complain;
import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.service.ComplainService;
import com.cqupt.service.EmpBrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/complain")
public class ComplainController {
    @Autowired
    private ComplainService complainService;

    @Autowired
    private EmpBrService empBrService;

    @PostMapping("/insert")
    public Result<Complain> insert(Complain complain){
        System.out.println(complain.getCompany());
        complain.setTime(LocalDateTime.now());
        boolean result = complainService.insert(complain);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/delete")
    public Result<Complain> delete(int id){
        boolean result = complainService.deleteByPrimaryKey(id);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @GetMapping ("find")
    public Result<List<Complain>> find(){
        List<Complain> complains = complainService.findAll();
        return new Result<List<Complain>>(ResultCode.SUCCESS, complains);
    }

    @PostMapping("/findName")
    public Result<List<Complain>> findName(String name){
        List<String> company = empBrService.findCompany(name);
        List<Complain> result = complainService.findName(company);
        return new Result<List<Complain>>(ResultCode.SUCCESS,result);
    }
}
