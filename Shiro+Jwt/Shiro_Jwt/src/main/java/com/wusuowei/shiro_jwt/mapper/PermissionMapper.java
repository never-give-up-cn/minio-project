package com.wusuowei.shiro_jwt.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.wusuowei.shiro_jwt.model.po.Permission;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author LGY
 */
public interface PermissionMapper extends BaseMapper<Permission> {

    @Select("SELECT * FROM sys_permission where id in \n" +
            "(SELECT permission_id from sys_role_permission where role_id in \n" +
            "(SELECT role_id from sys_user_role where user_id = 1)\n" +
            ")")
    List<Permission> getPermissionByUid(String uid);
}
