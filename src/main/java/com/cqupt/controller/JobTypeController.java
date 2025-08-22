package com.cqupt.controller;


import com.cqupt.entity.*;
import com.cqupt.service.JobTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/jobType")
public class JobTypeController {
    @Autowired
    private JobTypeService jobTypeService;

    @PostMapping("/insert")
    public Result<JobType> insert(@RequestBody JobType jobType){
        boolean result = jobTypeService.insert(jobType);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("find")
    public Result<List<JobType>> find(){
        List<JobType> jobTypes = jobTypeService.findAll();
        return new Result<List<JobType>>(ResultCode.SUCCESS, jobTypes);
    }

    @PostMapping("/delete")
    public Result<JobType> delete(Integer id){
        boolean result = jobTypeService.deleteByPrimaryKey(id);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }
}
