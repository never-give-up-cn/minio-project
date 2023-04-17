package com.wusuowei.shiro_jwt.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wusuowei.shiro_jwt.model.po.User;


/**
 * <p>
 * 用户表 服务类
 * </p>
 *
 * @author LGY
 * @since 2023-04-17
 */
public interface UserService extends IService<User> {

    User getUserByPass(String username, String password);
}
