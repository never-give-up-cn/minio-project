package com.wusuowei.auth.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.wusuowei.auth.model.dto.UserExt;
import com.wusuowei.auth.model.vo.AuthParamsVo;
import com.wusuowei.auth.service.AuthService;
import com.wusuowei.ucenter.exception.ServiceException;
import com.wusuowei.ucenter.mapper.UserMapper;
import com.wusuowei.ucenter.model.po.User;
import com.wusuowei.ucenter.service.RoleService;
import com.wusuowei.ucenter.utils.RespEnum;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @description 微信认证
 * @author LGY
 * @date 2023/04/11 18:58
 * @version 1.0.0
 */
@Service("wechat_open_authservice")
public class WxAuthServiceImpl implements AuthService {

    @Autowired
    UserMapper userMapper;

    @Autowired
    RoleService roleService;

    //微信认证方法
    @Override
    public UserExt execute(AuthParamsVo authParamsVo) {
        //获取账号
        String unionId = authParamsVo.getUnionid();
        User user = userMapper.selectOne(new LambdaQueryWrapper<User>().eq(User::getUnionid,unionId));
        if(user==null){
            throw new ServiceException(RespEnum.USER_NOT_EXISTS);
        }
        UserExt userExt = new UserExt();
        user.setRole(roleService.getRoles(String.valueOf(user.getId())));
        BeanUtils.copyProperties(user, userExt);

        return userExt;
    }
}
