package com.wusuowei.oauthserver.ucenter.controller;

import com.wusuowei.oauthserver.ucenter.model.po.User;
import com.wusuowei.oauthserver.ucenter.service.impl.GiteeAuthServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("gitee")
public class GiteeLoginController {

    @Autowired
    GiteeAuthServiceImpl giteeAuthService;

    @RequestMapping("/callback")
    public String callBack(String code, String state){

        //拿授权码申请令牌，查询用户
        User user = giteeAuthService.giteeAuth(code);
        if (user == null) {
            //重定向到一个错误页面
            return "redirect:http://www.xuecheng-plus.com/error.html";
        } else {
            String unionId = user.getUnionid();
            //重定向到登录页面，自动登录
            return "redirect:http://localhost:8080/login?unionId=" + unionId + "&authType=wx";
        }

    }

}
