package com.wusuowei.shiro_jwt_vue.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.shiro_jwt_vue.model.po.User;
import com.wusuowei.shiro_jwt_vue.model.vo.UserVo;
import com.wusuowei.shiro_jwt_vue.service.UserService;
import com.wusuowei.shiro_jwt_vue.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

@RestController
public class RegisterController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public R register(@RequestBody UserVo userVo){
        String md5Password = DigestUtils.md5DigestAsHex(userVo.getPassword().getBytes());
        User user = new User();
        user.setUsername(userVo.getUsername());
        user.setPassword(md5Password);
        userService.save(user);
        return R.ok();
    }

    /**
     * @description 检查用户名
     * @param username 用户名
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:09
     */
    @GetMapping("/check")
    public R countByUsername(@RequestParam String username) {
        long count = userService.count(new LambdaQueryWrapper<User>().eq(User::getUsername, username));
        if (count != 0) {
            return R.error("用户名已存在");
        }
        return R.ok();
    }
}
