package com.wusuowei.library.controller;


import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.crypto.SecureUtil;
import com.wusuowei.library.utils.DateUtil;
import com.wusuowei.library.utils.R;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.File;
import java.io.IOException;
import java.net.URLEncoder;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@RestController
@Api(value = "文件管理接口", tags = "文件管理接口")
public class FileController {

    private String fileUploadPath = "\\SpringBoot+Vue+Shiro图书管理系统\\libraryspringboot\\src\\main\\resources\\static\\file\\";

    @PostMapping("/upload")
    public R uploadImage(@RequestParam MultipartFile file) throws Exception {

        String parent = System.getProperty("user.dir");//项目根工程路径
        String datepath = DateUtil.getCurrentDatePath();
        String parentPath = parent + fileUploadPath + datepath;
        File pFile = new File(parentPath);
        if (!pFile.exists()) {
            pFile.mkdirs();
        }
        String url;
        // 获取文件的md5
        String md5 = SecureUtil.md5(file.getInputStream());
        // 从数据库查询是否存在相同的记录
        String filename = file.getOriginalFilename();
        long size = file.getSize();
        String suffix = filename.substring(filename.lastIndexOf("."));

        String fileUUID = IdUtil.fastSimpleUUID() + suffix;
        File imageFile = new File(parentPath + fileUUID);
        // 上传文件到磁盘
        file.transferTo(imageFile);
        // 数据库若不存在重复文件，则不删除刚才上传的文件
        url = "http://localhost:8443/file/" +datepath + fileUUID;


        //FileUtils.copyInputStreamToFile(file.getInputStream(),imageFile);

        return R.ok().setData(url);

    }

    /**
     * @description 下载
     * @param fileUUID 新文件
     * @param response 回答
     *
     * @author LGY
     * @date 2023/03/27 13:20
     */
    @GetMapping("/{fileUUID}")
    public void download(@PathVariable String fileUUID, HttpServletResponse response) throws IOException {
        // 根据文件的唯一标识码获取文件
        String parent = System.getProperty("user.dir");//项目根工程路径
        String parentPath = parent + fileUploadPath;
        File uploadFile = new File(parentPath + fileUUID);
        // 设置输出流的格式
        ServletOutputStream os = response.getOutputStream();
        response.addHeader("Content-Disposition", "attachment;filename=" + URLEncoder.encode(fileUUID, "UTF-8"));
        response.setContentType("application/octet-stream");

        // 读取文件的字节流
        os.write(FileUtil.readBytes(uploadFile));
        os.flush();
        os.close();
    }

}
