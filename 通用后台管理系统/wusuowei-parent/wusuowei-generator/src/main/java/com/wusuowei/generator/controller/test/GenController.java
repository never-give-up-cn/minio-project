//package com.wusuowei.generator.controller.test;
//
//import com.wusuowei.generator.mapper.GenTableMapper;
//import com.wusuowei.generator.util.GenManager;
//import com.wusuowei.generator.util.R;
//import lombok.extern.slf4j.Slf4j;
//import org.apache.commons.io.IOUtils;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//import javax.servlet.ServletOutputStream;
//import javax.servlet.http.HttpServletResponse;
//import java.io.IOException;
//
///**
// * MybatisPlus配置类
// *
// */
//@Slf4j
//@RestController
//public class GenController {
//    @Autowired
//    private GenManager genManager;
//    @Autowired
//    private GenTableMapper genTableMapper;
//
//   @GetMapping("/test")
//    public R test(String name, HttpServletResponse response){
//       // 这里还是和上面一样
//       byte[] bytes = genManager.generate();
//
//      // response.reset();
//       response.setContentType("application/octet-stream;charset=UTF-8");
//       response.setHeader("Content-Disposition" , "attachment; filename=" + "LGY" + ".zip");
//       response.addHeader("Content-Length" , "" + bytes.length);
//
//
//       try (ServletOutputStream out = response.getOutputStream()) {
//           IOUtils.write(bytes, out);
//        //   IoUtil.write(out,true,bytes);
//       } catch (IOException e) {
//          // log.error("{} 文件下载失败" , tableName, e);
//       }
//
//       return R.ok().setData(genTableMapper.selectById(3));
//   }
//
//
//}