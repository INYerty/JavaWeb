package org.inyert.controller;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.inyert.pojo.Result;
import org.inyert.utils.AliyunOSSOperator;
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
    //本地磁盘存储方案（不推荐）
    /*@PostMapping("/upload")
    //MultupartFile: 可以接收上传上来的文件，会存在/temp目录下
    public Result upload(String name, Integer age, MultipartFile file) throws IOException {
        log.info("接收到的参数：{},{},{}",name,age,file);

        //新的文件名
        String extension = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        String newFileName = UUID.randomUUID().toString()+ extension;

        file.transferTo(new File("D:/images/"+newFileName));
        return Result.success();
    }*/

    @Autowired
    private AliyunOSSOperator aliyunOSSOperator;

    //基于阿里云OSS的存储方案
    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws Exception {
        log.info("上传文件: {}", file.getOriginalFilename());
        //将文件交给OSS来存储管理
        String url = aliyunOSSOperator.upload(file.getBytes(), file.getOriginalFilename());
        log.info("文件上传到OSS对应的url"+ url);
        return Result.success(url);
    }
}
