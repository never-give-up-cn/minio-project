package com.wusuowei;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableConfigurationProperties
@EnableFeignClients("com.wusuowei.auth.feignclient")
@SpringBootApplication
public class AuthUcenterApplication {

    public static void main(String[] args) {
        SpringApplication.run(AuthUcenterApplication.class, args);
    }

}
