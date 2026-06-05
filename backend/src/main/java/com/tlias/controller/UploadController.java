package com.tlias.controller;

import com.tlias.pojo.Result;
import com.tlias.utils.AliyunOSSOperator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
public class UploadController {
    /**
     * 文件上传-本地磁盘存储方式
     * @param file
     * @return
     */
  /*  @PostMapping("/upload")
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("上传参数：username={},age={},file={}",name,age,file);

        String originalFilename = file.getOriginalFilename();

        String newFileName = UUID.randomUUID() + originalFilename;

        file.transferTo(new File("D:/images/" + newFileName));

        return Result.success();
    }
    */
    /**
     * 文件上传-阿里云OSS存储方式
     */
    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("上传参数：file={}",file);
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传成功，返回url：{}",url);
        return Result.success(url);
    }
}
