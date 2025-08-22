package com.cqupt.service.Impl;

import com.cqupt.service.UploadService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
@Service
public class UploadServiceImpl implements UploadService {
    //设置存储文件夹
    @Value("${file.upload.dir}")
    private String fileUploadDir;
    @Override
    //1.用MultipartFile类型来接收前端的文件
    public String uploadFile(MultipartFile file) {
        // 2.获取文件的全名
        String filename = file.getOriginalFilename();
        //3.给文件一个全新的名字
        String newname = System.currentTimeMillis() + filename.substring(filename.lastIndexOf("."));
        //5.把目录文件创建出来 如果目录不存在，则创建它
        File path = new File(fileUploadDir);
        if (!path.exists()) {path.mkdirs();}
        try{
            //根据newpath和newname创建一个新的File 实例
            File newfile = new File(path,newname);
            //把前端的初始file 转换成新的file
            file.transferTo(newfile);
        }catch (IOException e){
            throw new RuntimeException(e);
        }
        return newname;
    }
}
