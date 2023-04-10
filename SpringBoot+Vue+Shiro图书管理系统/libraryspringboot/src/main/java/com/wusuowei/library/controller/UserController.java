package com.wusuowei.library.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.library.model.po.User;
import com.wusuowei.library.service.UserService;
import com.wusuowei.library.utils.R;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.HtmlUtils;

import javax.servlet.http.HttpSession;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@RestController
@Api(value = "管理接口", tags = "用户管理接口")
public class UserController {

    @Autowired
    private UserService userService;

    // 用户登录
    @PostMapping("/login")
    public R login(@RequestBody User requestUser, HttpSession session) {
//        boolean flag = userService.login(user);
//        if(!flag){
//            return R.error(Constants.CODE_USER,"登录失败");
//        }
//        return R.ok().setData(user);
        String username = requestUser.getUsername();
        username = HtmlUtils.htmlEscape(username);

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<User>().eq(User::getUsername, username);
        wrapper.eq(User::getPassword,requestUser.getPassword());
        User user = userService.getOne(wrapper);
        if (null == user) {
            return  R.error(400,"登录失败");
        } else {
            session.setAttribute("user", user);
            return  R.ok("登录成功").setData(user);
        }
    }


    @PostMapping("/register")
    public R register(@RequestBody User user) {
        User one = userService.register(user);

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
