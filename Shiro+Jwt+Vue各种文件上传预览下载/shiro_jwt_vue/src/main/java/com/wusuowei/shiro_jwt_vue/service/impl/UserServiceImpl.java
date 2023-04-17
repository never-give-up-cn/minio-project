package com.wusuowei.shiro_jwt_vue.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wusuowei.shiro_jwt_vue.mapper.UserMapper;
import com.wusuowei.shiro_jwt_vue.model.po.User;
import com.wusuowei.shiro_jwt_vue.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 用户表 服务实现类
 * </p>
 *
 * @author LGY
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Override
    public User getUserByPass(String username, String password) {

        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<User>().eq(User::getUsername, username).eq(User::getPassword, password);
        return this.getOne(wrapper);
    }
}
