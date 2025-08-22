package com.cqupt.controller;


import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.entity.Resume;
import com.cqupt.entity.SAE;
import com.cqupt.service.ResumeService;
import com.cqupt.service.SAEService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/sae")
public class SAEController {
    @Autowired
    private SAEService saeService;
    @Autowired
    private ResumeService resumeService;

    @PostMapping("/insert")
    public Result<SAE> insert( SAE sae){
        boolean result = saeService.insert(sae);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/find")
    public Result<List<Resume>> find(Integer id){
        SAE result = saeService.findByPrimaryKey(id);
        Resume resume = resumeService.findByPrimaryKey(result.getsId());
        List<Resume> res = new ArrayList<>();
        res.add(resume);
        return new Result<List<Resume>>(ResultCode.SUCCESS,res);
    }

    @PostMapping("/update")
    public Result<Resume> update(Integer id){
        boolean result = saeService.updateByPrimaryKey(id);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/delete")
    public Result<Resume> delete(Integer id){
        boolean result = saeService.deleteByPrimaryKey(id);
        if (result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }
}
