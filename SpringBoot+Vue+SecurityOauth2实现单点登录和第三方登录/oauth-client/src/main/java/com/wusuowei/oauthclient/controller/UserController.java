package com.wusuowei.oauthclient.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @description 用户控制器
 * @author LGY
 * @date 2023/03/31 10:24
 * @version 1.0.0
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @RequestMapping("/get")
    public Object getUserInfo(Authentication authentication, HttpServletRequest request){

        System.out.println("safsf");
        return authentication;
    }
}