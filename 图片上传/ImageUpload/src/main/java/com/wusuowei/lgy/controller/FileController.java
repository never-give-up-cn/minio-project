package com.wusuowei.lgy.controller;

import com.wusuowei.lgy.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@RestController
public class FileController {

    @PostMapping("/file")
    public R uploadFile(@RequestParam("files") MultipartFile[] multipartFiles) throws IOException {
        String parentFile = System.getProperty("user.dir") + "/image/";//服务器保存图片的路径
        //如果父文件夹不存在，就创建
        File parent = new File(parentFile);
        if (!parent.getParentFile().exists()) {
            parent.mkdirs();
        }
        for (MultipartFile file : multipartFiles) {
            String filename = file.getOriginalFilename();  //获取上传文件的文件名，包含后缀
            String suffixName = filename.substring(filename.lastIndexOf("."));//文件后缀
            String randomFileName = RandomStringUtils.random(6, true, true);//生成6个字符的随机串
            String nowName = randomFileName + suffixName;//最后保存在服务器时的文件名

            File file1 = new File(parent, nowName);
            //将文件保存入服务器
            file.transferTo(file1);
        }
        return R.ok("文件上传成功");
    }

    @GetMapping("/test")
    public String aa() {
        return "afaf";
    }

    @GetMapping("/filelist")
    public List<String> getURL() {
        String parentFile = System.getProperty("user.dir") + "/image";//服务器保存图片的路径
        ArrayList<String> urls = new ArrayList<>();
        File file = new File(parentFile);
        File[] list = file.listFiles();
        if (list == null) {
            return null;
        }
        for (File s : list) {
            urls.add("http://localhost:8088/file/" + s.getName());
        }
        return urls;
    }
}
