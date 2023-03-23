package com.wusuowei.lgy;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@MapperScan("com.wusuowei.lgy.mapper")
@SpringBootApplication
public class LoginAndRegisterApplication {

    public static void main(String[] args) {
        SpringApplication.run(LoginAndRegisterApplication.class, args);
    }

}
