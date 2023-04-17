package com.wusuowei.shiro_jwt_vue.controller;


import com.wusuowei.shiro_jwt_vue.model.po.User;
import com.wusuowei.shiro_jwt_vue.service.UserService;
import com.wusuowei.shiro_jwt_vue.utils.JWTUtil;
import com.wusuowei.shiro_jwt_vue.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;

@RestController
public class LoginController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public R login(@RequestBody User user) throws UnsupportedEncodingException {
        String md5Password = DigestUtils.md5DigestAsHex(user.getPassword().getBytes());
        User one = userService.getUserByPass(user.getUsername(), md5Password);
        Assert.notNull(user, "用户名或密码错误");
        String token = JWTUtil.createToken(one);
        HashMap<String, Object> map = new HashMap<>();
        map.put("token",token);
        map.put("user",one);
        return R.ok().setData(map);
    }

    @RequestMapping(path = "/unauthorized/{message}")
    public R unauthorized(@PathVariable String message) throws UnsupportedEncodingException {
        return R.error(message);
    }


}
