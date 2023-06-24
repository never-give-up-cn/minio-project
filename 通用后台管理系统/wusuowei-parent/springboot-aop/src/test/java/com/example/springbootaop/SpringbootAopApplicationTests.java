package com.example.springbootaop;

import com.example.springbootaop.service.DemoService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringbootAopApplicationTests {

    @Autowired
    private DemoService demoService;
    @Test
    void contextLoads() {
        demoService.divide(1, 2);
        demoService.add(3, 4);

    }

}
