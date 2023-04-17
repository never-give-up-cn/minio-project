package com.wusuowei.shiro_jwt_vue.service.impl;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wusuowei.shiro_jwt_vue.mapper.MenuMapper;
import com.wusuowei.shiro_jwt_vue.model.po.Menu;
import com.wusuowei.shiro_jwt_vue.service.MenuService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

/**
 * <p>
 * 菜单 服务实现类
 * </p>
 *
 * @author LGY
 */
@Slf4j
@Service
public class MenuServiceImpl extends ServiceImpl<MenuMapper, Menu> implements MenuService {


    @Override
    public List<Menu> getPermission(Set<Integer> rids) {

        LambdaQueryWrapper<Menu> wrapper = new LambdaQueryWrapper<Menu>().inSql(Menu::getId, "SELECT menu_id FROM sys_role_menu WHERE role_id in (1,2)");
        List<Menu> list = this.list(wrapper);
        return list;
    }
}
