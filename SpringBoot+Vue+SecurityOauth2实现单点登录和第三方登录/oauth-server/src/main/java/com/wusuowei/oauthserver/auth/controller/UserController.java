package com.wusuowei.oauthserver.auth.controller;

import io.jsonwebtoken.Jwts;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.nio.charset.StandardCharsets;

@RestController
@RequestMapping("/user")
public class UserController {
    @RequestMapping("/getCurrentUser")
    public Object getUserInfo(Authentication authentication, HttpServletRequest request){

        String token = request.getHeader("Authorization");
        token = token.split("\\s+")[1];
        System.out.println(authentication.getPrincipal());

        return Jwts.parser()
                .setSigningKey("test_key".getBytes(StandardCharsets.UTF_8))
                .parseClaimsJws(token)
                .getBody()
                ;
    }
}