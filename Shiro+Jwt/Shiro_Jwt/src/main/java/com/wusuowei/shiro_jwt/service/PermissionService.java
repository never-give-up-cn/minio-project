package com.wusuowei.shiro_jwt.service;

import com.wusuowei.shiro_jwt.model.po.Permission;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LGY
 * @since 2023-04-19
 */
public interface PermissionService extends IService<Permission> {

    List<Permission> getPermissionByUid(String uid);
}
