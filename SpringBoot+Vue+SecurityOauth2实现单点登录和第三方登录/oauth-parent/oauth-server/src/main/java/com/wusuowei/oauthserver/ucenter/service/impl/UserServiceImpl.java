package com.wusuowei.oauthserver.ucenter.service.impl;

import com.alibaba.fastjson2.JSON;
import com.wusuowei.oauthserver.ucenter.mapper.MenuMapper;
import com.wusuowei.oauthserver.ucenter.model.dto.UserExt;
import com.wusuowei.oauthserver.ucenter.model.po.Menu;
import com.wusuowei.oauthserver.ucenter.model.vo.AuthParamsVo;
import com.wusuowei.oauthserver.ucenter.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author lgy
 */
@Slf4j
@Service
public class UserServiceImpl implements UserDetailsService {

    @Autowired
    MenuMapper menuMapper;

    @Autowired
    ApplicationContext applicationContext;

    /**
     * @description 封装前端传来的参数，根据不同类型调用不同的认证方式进行认证
     * @param s s
     * @return {@link UserDetails }
     * @author LGY
     * @date 2023/03/31 17:22
     */
    @Override
    public UserDetails loadUserByUsername(String s) throws UsernameNotFoundException {
        AuthParamsVo paramsVo = null;
        try {
            paramsVo = JSON.parseObject(s, AuthParamsVo.class);
        } catch (Exception e) {
            throw new RuntimeException("认证请求数据格式不对");
        }
        //认证方式,
        String authType = paramsVo.getAuthType();
        //从spring容器中拿具体的认证bean实例
        AuthService authService = applicationContext.getBean(authType + "_authservice", AuthService.class);
        //开始认证,认证成功拿到用户信息
        UserExt UserExt = authService.execute(paramsVo);

        return getUserPrincipal(UserExt);
    }

    public UserDetails getUserPrincipal(UserExt user) {

        String password = user.getPassword();
        //查询用户权限
        List<Menu> menus = menuMapper.selectPermissionByUserId(user.getId());
        List<String> permissions = new ArrayList<>();
        if (menus.size() <= 0) {
            //用户权限,如果不加则报Cannot pass a null GrantedAuthority collection
            permissions.add("p1");
        } else {
            menus.forEach(menu -> {
                permissions.add("ROLE_" + menu.getPerms());
            });
        }
        //将用户权限放在XcUserExt中
        //user.setPermissions(permissions);
        //为了安全在令牌中不放密码
        user.setPassword(null);
        //将user对象转json
        String userString = com.alibaba.fastjson.JSON.toJSONString(user);
        String[] authorities = permissions.toArray(new String[0]);

        //这里会将
        UserDetails userDetails = User.withUsername(userString).password(password).authorities(authorities).build();
        return userDetails;
    }
}
