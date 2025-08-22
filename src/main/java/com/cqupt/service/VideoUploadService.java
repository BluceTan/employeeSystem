package com.cqupt.service;

import com.cqupt.entity.VideoUpload;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

public interface VideoUploadService {
    public VideoUpload savaVideoTest(MultipartFile file, String SavePath);
}
