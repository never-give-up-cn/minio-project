package com.wusuowei.library.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wusuowei.library.mapper.UserMapper;
import com.wusuowei.library.model.po.User;
import com.wusuowei.library.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author lgy
 */
@Slf4j
@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired
    UserMapper userMapper;

    @Override
    public boolean login(User user) {
        String username = user.getUsername();
        String password = user.getPassword();
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(User::getUsername,username).and(w->w.eq(User::getPassword,password));

        return userMapper.selectOne(wrapper) != null;
    }

    @Override
    public User register(User user) {

        userMapper.insert(user);
        return user;
    }

}
