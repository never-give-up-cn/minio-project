package com.wusuowei.auth.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.ucenter.model.po.Menu;
import com.wusuowei.ucenter.model.po.User;
import com.wusuowei.ucenter.model.po.UserRole;
import com.wusuowei.ucenter.model.vo.UserVo;
import com.wusuowei.ucenter.service.MenuService;
import com.wusuowei.ucenter.service.UserRoleService;
import com.wusuowei.ucenter.service.UserService;
import com.wusuowei.ucenter.utils.R;
import com.wusuowei.ucenter.utils.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.Authentication;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;

@RestController
public class SecurityUserController {

    //refresh-expire续期过期时间
    private static Long REFRESHTOKENEXPIRE;

    @Value("${jwt.refreshtoken-expire}")
    public void setRefreshExpire(Long refreshExpire){
        this.REFRESHTOKENEXPIRE = refreshExpire;
    }
    @Autowired
    private UserService userService;
    @Autowired
    private MenuService menuService;
    @Autowired
    private UserRoleService userRoleService;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    ApplicationContext applicationContext;
    @PostMapping("/login")
    public R login(Authentication authentication, HttpServletRequest request) throws UnsupportedEncodingException {
        String userJson = (String) authentication.getPrincipal();
        User user = JSON.parseObject(userJson, User.class);

        List<Menu> menus = menuService.getUserMenus(user.getId());
        HashMap<String, Object> resmap = new HashMap<>();
        resmap.put("user",user);
        resmap.put("menus",menus);
        String authorization = request.getHeader("Authorization");
        String[] split = authorization.split("\\s+");
        String access_token = split[1];
        redisUtil.hset("accessToken",String.valueOf(user.getId()),access_token, REFRESHTOKENEXPIRE);
        return R.ok("登录成功！").setData(resmap);
    }

    @PostMapping("/register")
    public R register(@RequestBody UserVo userVo) throws UnsupportedEncodingException {
        String md5Password = DigestUtils.md5DigestAsHex(userVo.getPassword().getBytes());
        User user = new User();
        user.setUsername(userVo.getUsername());
        user.setNickname(userVo.getUsername());
        user.setPassword(md5Password);
        userService.save(user);

        //设置默认角色
        UserRole userRole = new UserRole();
        userRole.setUserId(user.getId().toString());
        userRole.setRoleId("2");
        userRoleService.save(userRole);

        return R.ok();
    }

//    @PostMapping("/logout")
//    public R logout() {
//        User user = (User) SecurityUtils.getSubject().getPrincipal();
//        redisUtil.hdel("refreshToken",user.getId().toString());
//        redisUtil.hdel("userInfo",user.getId().toString());
//        redisUtil.hdel("userPower","permission:"+user.getId());
//        redisUtil.hdel("userPower","roles:"+user.getId());
//        System.out.println(user);
//        return R.ok();
//
//    }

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
