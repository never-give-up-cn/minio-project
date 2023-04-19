package com.wusuowei.shiro_jwt.service.impl;

import com.wusuowei.shiro_jwt.model.po.RolePermission;
import com.wusuowei.shiro_jwt.mapper.RolePermissionMapper;
import com.wusuowei.shiro_jwt.service.RolePermissionService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.beans.factory.annotation.Autowired;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author LGY
 */
@Slf4j
@Service
public class RolePermissionServiceImpl extends ServiceImpl<RolePermissionMapper, RolePermission> implements RolePermissionService {

}
