package com.wusuowei.springboot.controller;


import com.wusuowei.springboot.utils.DateUtil;
import com.wusuowei.springboot.utils.R;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.io.FileUtils;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;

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
@RequestMapping("file")
public class FileController {

    @PostMapping("/upload")
    public R uploadImage(@RequestParam MultipartFile file) throws Exception {

        String parent = System.getProperty("user.dir");//项目根工程路径
        String parentPath = parent + "\\SpringBoot+Vue后台管理系统\\springboot\\src\\main\\resources\\static\\userAvatar\\";
        File pFile = new File(parentPath);
        if(!pFile.exists()){
            pFile.mkdirs();
        }
        String filename = file.getOriginalFilename();
        String suffix = filename.substring(filename.lastIndexOf("."));
        String nowFilename = DateUtil.getCurrentDatePath()+ RandomStringUtils.random(6,true,true) +suffix;
        File imageFile = new File(parentPath+nowFilename);
        FileUtils.copyInputStreamToFile(file.getInputStream(),imageFile);

        return R.ok().setData("image/userAvatar/"+nowFilename);

    }
}
