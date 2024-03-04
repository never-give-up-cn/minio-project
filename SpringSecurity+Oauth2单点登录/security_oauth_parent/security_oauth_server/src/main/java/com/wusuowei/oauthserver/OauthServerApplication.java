package com.wusuowei.oauthserver;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OauthServerApplication {
    private static final Logger logger = LoggerFactory.getLogger(OauthServerApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(OauthServerApplication.class, args);
        logger.info("\n\n\n博主博客地址：https://blog.csdn.net/weixin_51603038\n\n\n");
    }

}
