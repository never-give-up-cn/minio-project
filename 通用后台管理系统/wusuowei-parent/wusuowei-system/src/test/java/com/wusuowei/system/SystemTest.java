package com.wusuowei.system;

import com.wusuowei.system.mapper.SysFileMapper;
import com.wusuowei.system.model.po.SysFile;
import com.wusuowei.system.model.vo.PageFileVo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

@SpringBootTest
public class SystemTest {

    @Autowired
    private SysFileMapper sysFileMapper;

    @Test
    void testPage(){
        PageFileVo pageFileVo = new PageFileVo();
        pageFileVo.setPageNum(1);
        pageFileVo.setPageSize(2);
     //  pageFileVo.setFileName("LGY");
        pageFileVo.setFileType("image");
        pageFileVo.setStartTime("2023-05-01 23:39:25");
        pageFileVo.setEndTime("2023-05-03 23:39:25");

        List<SysFile> page = sysFileMapper.findPage(pageFileVo);
        System.out.println(page);

    }
}
