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
 * @description gitee认证
 * @author LGY
 * @date 2023/04/11 18:57
 * @version 1.0.0
 */
@Service("gitee_authservice")
public class GiteeAuthServiceImpl implements AuthService {

    @Autowired
    UserMapper userMapper;

    @Autowired
    GiteeAuthServiceImpl currentProxy;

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
        user.setRole(roleService.getRoles(String.valueOf(user.getId())));
        UserExt userExt = new UserExt();
        BeanUtils.copyProperties(user, userExt);

        return userExt;
    }
}
