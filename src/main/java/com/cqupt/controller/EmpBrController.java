package com.cqupt.controller;


import com.cqupt.entity.EmpBr;
import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.service.EmpBrService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/empBr")
public class EmpBrController {
    @Autowired
    private EmpBrService empBrService;

    @PostMapping("/insert")
    public Result<EmpBr> insert(@RequestBody EmpBr empBr){
        System.out.println(empBr.getStartDate());
        boolean empBr_result = empBrService.insert(empBr);
        if (empBr_result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("/update")
    public Result<EmpBr> update(@RequestBody EmpBr empBr){
        System.out.println(empBr.geteId());
        boolean empBr_result = empBrService.update(empBr);
        if (empBr_result) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("find")
    public Result<List<EmpBr>> find(){
        List<EmpBr> empBr_result = empBrService.findAll();
        return new Result<List<EmpBr>>(ResultCode.SUCCESS,empBr_result);
    }

    @PostMapping("deleteName")
    public Result<EmpBr> deleteName(String name){
        boolean e = empBrService.deleteName(name);
        if (e) {
            return new Result<>(ResultCode.SUCCESS);
        }
        return new Result<>(ResultCode.FAILED);
    }

    @PostMapping("findId")
    public Result<EmpBr> findId(Integer eId){
        EmpBr empBr_result = empBrService.findByPrimaryKey(eId);
        return new Result<EmpBr>(ResultCode.SUCCESS,empBr_result);
    }

    @PostMapping("findClass")
    public Result<List<EmpBr>> findClass(Integer classification){
        List<EmpBr> empBr_result = empBrService.findClass(classification);
        return new Result<List<EmpBr>>(ResultCode.SUCCESS,empBr_result);
    }

    @PostMapping("findName")
    public Result<List<EmpBr>> findName(String name){
        List<EmpBr> empBr_result = empBrService.findName(name);
        return new Result<List<EmpBr>>(ResultCode.SUCCESS,empBr_result);
    }


}
