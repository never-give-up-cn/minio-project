package com.wusuowei.ucenter.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.wusuowei.ucenter.model.po.SysMenu;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 菜单 服务类
 * </p>
 *
 * @author LGY
 * @since 2023-04-17
 */
public interface ISysMenuService extends IService<SysMenu> {

    List<SysMenu> getPermission(Set<Integer> rids);

    List<SysMenu> getUserMenus(String id);

    Object findMenus(String name);

    List<SysMenu> getPermissionByUid(String uid);

    boolean hasChildByMenuId(Integer menuIds);

    boolean checkMenuExistRole(Integer menuIds);
}
