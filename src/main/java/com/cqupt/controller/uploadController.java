package com.cqupt.controller;

import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.cqupt.service.UploadService;
import org.springframework.web.multipart.MultipartFile;


@RestController
@CrossOrigin
@RequestMapping("/upload")
public class uploadController {
    @Autowired
    private UploadService uploadService;
    @PostMapping("/uploadFile")
    public Result<String> uploadFile(MultipartFile file){
     String result= uploadService.uploadFile(file);
     return new Result<>(ResultCode.SUCCESS, result);
    }
}
