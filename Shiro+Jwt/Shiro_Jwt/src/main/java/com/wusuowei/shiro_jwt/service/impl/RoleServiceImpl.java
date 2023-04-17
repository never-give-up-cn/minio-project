package com.wusuowei.shiro_jwt_vue.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wusuowei.shiro_jwt_vue.mapper.RoleMapper;
import com.wusuowei.shiro_jwt_vue.model.po.Role;
import com.wusuowei.shiro_jwt_vue.service.RoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;


/**
 * <p>
 * 角色表 服务实现类
 * </p>
 *
 * @author LGY
 */
@Slf4j
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

    @Override
    public List<Role> getRoles(String uid) {

        QueryWrapper<Role> wrapper = new QueryWrapper<Role>().inSql("id", "SELECT role_id FROM sys_user_role WHERE user_id=" + uid);
        List<Role> list = this.list(wrapper);
        return list;
    }
}
