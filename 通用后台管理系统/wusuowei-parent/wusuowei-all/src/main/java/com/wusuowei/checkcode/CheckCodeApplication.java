package com.wusuowei.checkcode;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@ComponentScan("com.wusuowei")
@SpringBootApplication
public class CheckCodeApplication {

    public static void main(String[] args) {
        SpringApplication.run(CheckCodeApplication.class, args);
    }

}
