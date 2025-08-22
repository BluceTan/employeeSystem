package com.cqupt.controller;

import com.cqupt.entity.JobType;
import com.cqupt.entity.Result;
import com.cqupt.entity.ResultCode;
import com.cqupt.entity.VideoUpload;
import com.cqupt.mapper.VideoUploadMapper;
import org.apache.coyote.Request;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

@RestController
@RequestMapping("/SelectVideo")
public class SelectVedioController {

        @Autowired
        private VideoUploadMapper videoUploadMapper;

        @CrossOrigin
        //返回视频路径前端即可播放 和展示图片一样
        @GetMapping("/policemen/{videoId}")
        public ResponseEntity<Resource> videoPreview(@PathVariable("videoId") Integer videoId) throws Exception {
            // 调用查询方法，根据ID查询对应的视频信息
            VideoUpload videoPathList = videoUploadMapper.SelectVideoId(videoId);
            if (videoPathList == null) {
                // 如果找不到视频，返回404状态码
                return ResponseEntity.notFound().build();
            }

            // 从视频信息中获取视频路径
            String videoPathUrl = videoPathList.getVideoUrl();
            Path filePath = Paths.get(videoPathUrl);

            // 检查文件是否存在
            if (Files.exists(filePath)) {
                // 获取视频的类型（MIME类型）
                String mimeType = Files.probeContentType(filePath);
                if (mimeType == null) {
                    // 如果探测不到MIME类型，可以使用默认的MIME类型，如"application/octet-stream"
                    mimeType = "application/octet-stream";
                }

                // 使用Spring的Resource和ResponseEntity来发送文件作为响应体
                Resource resource = new UrlResource(filePath.toUri());
                if (resource.exists()) {
                    return ResponseEntity.ok()
                            .contentType(MediaType.parseMediaType(mimeType))
                            .body(resource);
                } else {
                    // 资源存在但无法访问，返回错误
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
                }
            } else {
                // 文件不存在，返回404状态码
                return ResponseEntity.notFound().build();
            }
        }

        // 查询视频表格列表的接口
        @CrossOrigin
        @GetMapping("/table")
        public Result<List<VideoUpload>> videoTable() {
            // 调用搜索方法查询所有视频信息，成表格展示前端
            List<VideoUpload> result = videoUploadMapper.SelectVideoAll();
            return new Result<List<VideoUpload>>(ResultCode.SUCCESS, result);
        }

}
