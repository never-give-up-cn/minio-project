package com.wusuowei.oauthserver.ucenter.controller;

import com.wusuowei.oauthserver.ucenter.model.po.User;
import com.wusuowei.oauthserver.ucenter.service.impl.WxAuthServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("wx")
public class WxLoginController {

    @Autowired
    WxAuthServiceImpl wxAuthService;

    @RequestMapping("/callback")
    public String callBack(String code, String state){

        //拿授权码申请令牌，查询用户
        User user = wxAuthService.wxAuth(code);
        if (user == null) {
            //重定向到一个错误页面
            return "redirect:http://www.xuecheng-plus.com/error.html";
        } else {
            String username = user.getUsername();
            //重定向到登录页面，自动登录
            return "redirect:http://localhost:8080/login?username=" + username + "&authType=wx";
        }

    }

}
