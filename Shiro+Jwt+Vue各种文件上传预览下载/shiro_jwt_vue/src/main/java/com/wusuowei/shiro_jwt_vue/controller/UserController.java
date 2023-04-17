package com.wusuowei.shiro_jwt_vue.controller;


import com.wusuowei.shiro_jwt_vue.service.UserService;
import com.wusuowei.shiro_jwt_vue.utils.R;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresAuthentication;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@RestController
@Api(value = "管理接口",tags = "管理接口")
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    @RequiresAuthentication
    @GetMapping("/test")
    public R test(){
        return R.ok("test");
    }

    @RequiresRoles("admin")
    @GetMapping("/admin")
    public R admin(){
        return R.ok("admin");
    }


}
