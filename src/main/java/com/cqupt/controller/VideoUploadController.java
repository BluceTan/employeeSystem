package com.cqupt.controller;

import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.entity.VideoUpload;
import com.cqupt.service.VideoUploadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

//接口：前端视频上传
@RestController
@CrossOrigin
//一级地址
@RequestMapping("/api")
public class VideoUploadController {
    @Autowired
    private VideoUploadService videoUploadService;
    @PostMapping(value = "/uploadVideo3")

    public Result<VideoUpload> savaVideoTest(@RequestParam("file") MultipartFile file, @RequestParam String SavePath){
        VideoUpload result=videoUploadService.savaVideoTest(file,SavePath);
        return new Result<>(ResultCode.SUCCESS, result);
    }

}
