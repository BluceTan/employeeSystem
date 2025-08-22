package com.cqupt.controller;

import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.entity.Resume;
import com.cqupt.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/resume")
public class ResumeController {
    @Autowired
    private ResumeService resumeService;

    @PostMapping("/insert")
    public Result<Resume> insert(Resume resume){
        boolean resume1 = resumeService.insert(resume);
        if (resume1) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/update")
    public Result<Resume> update(Resume resume){
        boolean resume1 = resumeService.update(resume);
        if (resume1) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("find")
    public Result<Resume> find(Integer sId){
        Resume resume1 = resumeService.findByPrimaryKey(sId);
        return new Result<>(ResultCode.SUCCESS, resume1);
    }
}
