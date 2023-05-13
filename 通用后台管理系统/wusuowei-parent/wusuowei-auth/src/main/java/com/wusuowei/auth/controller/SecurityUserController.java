package com.wusuowei.auth.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.common.config.WuSuoWeiConfig;
import com.wusuowei.common.constant.CacheConstants;
import com.wusuowei.common.model.po.ComUser;
import com.wusuowei.common.model.po.SysLogininfor;
import com.wusuowei.common.utils.SecurityUserUtil;
import com.wusuowei.ucenter.model.po.SysMenu;
import com.wusuowei.ucenter.model.po.SysUser;
import com.wusuowei.ucenter.model.po.SysUserRole;
import com.wusuowei.ucenter.model.vo.UserVo;
import com.wusuowei.ucenter.service.ISysMenuService;
import com.wusuowei.ucenter.service.ISysUserRoleService;
import com.wusuowei.ucenter.service.ISysUserService;
import com.wusuowei.ucenter.utils.LoginInfoUtil;
import com.wusuowei.ucenter.utils.R;
import com.wusuowei.ucenter.utils.RedisUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;

@RestController
public class SecurityUserController {

    @Autowired
    private WuSuoWeiConfig wuSuoWeiConfig;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private ISysUserService userService;
    @Autowired
    private ISysMenuService menuService;
    @Autowired
    private ISysUserRoleService userRoleService;
    @Autowired
    private RedisUtil redisUtil;
    @Autowired
    ApplicationContext applicationContext;

    @PostMapping("/login")
    public R login(@RequestHeader("Authorization") String authorization, HttpServletRequest request) throws UnsupportedEncodingException {
        HashMap<String, Object> resmap = new HashMap<>();
        String[] split = authorization.split("\\s+");
        String access_token = split[1];
        List<SysMenu> sysMenus = null;
        ComUser comUser = null;
        try {
            comUser = SecurityUserUtil.getSecurityUser();
            sysMenus = menuService.getUserMenus(comUser.getId());
            resmap.put("user", comUser);
            resmap.put("menus", sysMenus);
            redisUtil.hset(CacheConstants.ACCESS_TOKEN_KEY, comUser.getId(), access_token, wuSuoWeiConfig.getRefreshTokenexpire());
            SysLogininfor logininfor = LoginInfoUtil.recordSuccessLoginInfo(comUser, request, "登录成功");
            redisUtil.hdel(CacheConstants.LOGIN_TOKEN_KEY,comUser.getId());
            logininfor.setUid(comUser.getId());
            redisUtil.hset(CacheConstants.LOGIN_TOKEN_KEY,comUser.getId(),logininfor, wuSuoWeiConfig.getExpire()); //在线用户记录
        } catch (Exception e) {
            LoginInfoUtil.recordErrorLoginInfo(comUser, request, e.getMessage());
            return R.error("登录失败！");
        }
        return R.ok("登录成功！").setData(resmap);
    }


    @PostMapping("/register")
    public R register(@RequestBody UserVo userVo) {
        String md5Password = passwordEncoder.encode(userVo.getPassword());
        SysUser sysUser = new SysUser();
        sysUser.setUsername(userVo.getUsername());
        sysUser.setNickname(userVo.getUsername());
        sysUser.setPassword(md5Password);
        userService.save(sysUser);

        //设置默认角色
        SysUserRole sysUserRole = new SysUserRole();
        sysUserRole.setUserId(sysUser.getId());
        sysUserRole.setRoleId("2");
        userRoleService.save(sysUserRole);

        return R.ok();
    }

    @PostMapping("/logout")
    public R logout(Authentication authentication) {
        String userJson = (String) authentication.getPrincipal();
        SysUser sysUser = JSON.parseObject(userJson, SysUser.class);
        redisUtil.hdel(CacheConstants.ACCESS_TOKEN_KEY, sysUser.getId());
        redisUtil.hdel(CacheConstants.LOGIN_TOKEN_KEY,sysUser.getId());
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
        long count = userService.count(new LambdaQueryWrapper<SysUser>().eq(SysUser::getUsername, username));
        if (count != 0) {
            return R.error("用户名已存在");
        }
        return R.ok();
    }


}
