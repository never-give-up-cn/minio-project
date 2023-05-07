package com.wusuowei.ucenter.service.impl;


import cn.hutool.core.collection.CollUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wusuowei.ucenter.mapper.SysRoleMapper;
import com.wusuowei.ucenter.mapper.SysRoleMenuMapper;
import com.wusuowei.ucenter.model.po.SysMenu;
import com.wusuowei.ucenter.model.po.SysRole;
import com.wusuowei.ucenter.model.po.SysRoleMenu;
import com.wusuowei.ucenter.service.ISysMenuService;
import com.wusuowei.ucenter.service.ISysRoleService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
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
public class SysRoleServiceImpl extends ServiceImpl<SysRoleMapper, SysRole> implements ISysRoleService {

    @Resource
    private SysRoleMenuMapper sysRoleMenuMapper;

    @Resource
    private ISysMenuService ISysMenuService;


    @Override
    public List<SysRole> getRoles(String uid) {

        QueryWrapper<SysRole> wrapper = new QueryWrapper<SysRole>().inSql("id", "SELECT role_id FROM sys_user_role WHERE user_id=" + uid);
        List<SysRole> list = this.list(wrapper);
        return list;
    }

    @Transactional
    @Override
    public void setRoleMenu(Integer roleId, List<Integer> menuIds) {

        // 先删除当前角色id所有的绑定关系
        sysRoleMenuMapper.deleteByRoleId(roleId);

        // 再把前端传过来的菜单id数组绑定到当前的这个角色id上去
        List<Integer> menuIdsCopy = CollUtil.newArrayList(menuIds);
        for (Integer menuId : menuIds) {
            SysMenu sysMenu = ISysMenuService.getById(menuId);
            if (sysMenu.getPid() != null && !menuIdsCopy.contains(sysMenu.getPid())) { // 二级菜单 并且传过来的menuId数组里面没有它的父级id
                // 那么我们就得补上这个父级id
                SysRoleMenu roleMenu = new SysRoleMenu();
                roleMenu.setRoleId(roleId);
                roleMenu.setMenuId(sysMenu.getPid());
                sysRoleMenuMapper.insert(roleMenu);
                menuIdsCopy.add(sysMenu.getPid());
            }
            SysRoleMenu sysRoleMenu = new SysRoleMenu();
            sysRoleMenu.setRoleId(roleId);
            sysRoleMenu.setMenuId(menuId);
            sysRoleMenuMapper.insert(sysRoleMenu);
        }
    }

    @Override
    public List<Integer> getRoleMenu(Integer roleId) {

        return sysRoleMenuMapper.selectByRoleId(roleId);
    }


}
