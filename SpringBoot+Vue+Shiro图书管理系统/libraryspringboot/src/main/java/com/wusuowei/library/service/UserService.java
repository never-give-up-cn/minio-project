package com.wusuowei.library.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.wusuowei.library.model.po.User;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author lgy
 * @since 2023-03-21
 */
public interface UserService extends IService<User> {

    boolean login(User user);

    User register(User user);
}
