package com.wusuowei.auth;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;

@SpringBootTest
public class AuthTest {

    @Autowired
    PasswordEncoder passwordEncoder;

    @Test
    void testPassword(){
        String encode = passwordEncoder.encode("123");
        System.out.println(encode);
    }
}
