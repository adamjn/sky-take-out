package com.sky.controller.admin;

import com.sky.constant.MessageConstant;
import com.sky.result.ResponseEntityWrapper;
import com.sky.utils.AliOssUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.UUID;

/**
 * 通用接口
 */
@RestController
@RequestMapping("/admin/common")
@Api(tags = "通用接口")
@Slf4j
public class CommonController {
    @Autowired
    private AliOssUtil aliOssUtil;

    @PostMapping("/upload")
    @ApiOperation(value = "上传文件", notes = "上传文件")
    public ResponseEntity<ResponseEntityWrapper<String>> upload(MultipartFile file) {
        log.info("上传文件：{}", file.getOriginalFilename());
        try {
            //原始文件名
            String originalFilename = file.getOriginalFilename();
            //截取原始文件名的后缀
            String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
            //构造新文件名称
            String objectName = UUID.randomUUID().toString() + extension;
            //文件的请求路径
            String url = aliOssUtil.upload(file.getBytes(), objectName);
            return ResponseEntityWrapper.success(url);
        } catch (IOException e) {
            log.error("上传文件失败：{}", e.getMessage());
        }
        return ResponseEntityWrapper.error(MessageConstant.UPLOAD_FAILED);
    }
}