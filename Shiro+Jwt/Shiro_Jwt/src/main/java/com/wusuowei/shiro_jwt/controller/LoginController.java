package com.wusuowei.shiro_jwt.controller;


import com.wusuowei.shiro_jwt.model.po.User;
import com.wusuowei.shiro_jwt.service.UserService;
import com.wusuowei.shiro_jwt.utils.JWTUtil;
import com.wusuowei.shiro_jwt.utils.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;

@RestController
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public Result login(@RequestParam String username, @RequestParam String password) throws UnsupportedEncodingException {
        String md5Password = DigestUtils.md5DigestAsHex(password.getBytes());
        User user = userService.getUserByPass(username, md5Password);
        Assert.notNull(user, "用户名或密码错误");
        String token = JWTUtil.createToken(user);
        return Result.succ(200, "登陆成功", token);
    }

    @RequestMapping(path = "/unauthorized/{message}")
    public Result unauthorized(@PathVariable String message) throws UnsupportedEncodingException {
        return Result.fail(message);
    }
}
