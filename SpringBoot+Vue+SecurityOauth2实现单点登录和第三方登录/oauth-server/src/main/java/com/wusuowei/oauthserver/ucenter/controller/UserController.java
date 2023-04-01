package com.wusuowei.oauthserver.ucenter.controller;

import com.wusuowei.oauthserver.ucenter.utils.R;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("user")
public class UserController {

    @PostMapping("/getUser")
    public R getUser(Authentication authentication, HttpServletRequest httpServletRequest){

        return R.ok().setData(authentication.getPrincipal());
    }
}
