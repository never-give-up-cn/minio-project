package com.wusuowei.shiro_jwt_vue;

import com.wusuowei.shiro_jwt_vue.mapper.DictMapper;
import com.wusuowei.shiro_jwt_vue.utils.MinioUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.annotation.Resource;

@SpringBootTest
class ShiroJwtVueApplicationTests {

    @Autowired
    private DictMapper dictMapper;


    @Resource
    private MinioUtils minioUtils;

//    @Test
//    public void download() throws Exception {
//        InputStream video = minioUtils.download("video", "1682592001904WIN_20221213_13_45_43_Pro.mp4");
//        File file = new File("E:\\Java\\springboot-vue\\Shiro+Jwt+Vue各种文件上传预览下载\\shiro_jwt_vue\\src\\main\\resources\\1.mp4");
//        FileOutputStream fileOutputStream = new FileOutputStream(file);
//        byte[] bytes = new byte[1024];
//        int length;
//        while((length=video.read(bytes))!=-1){
//            fileOutputStream.write(bytes,0,length);
//        }
//        video.close();
//        fileOutputStream.close();
//
//    }

}
