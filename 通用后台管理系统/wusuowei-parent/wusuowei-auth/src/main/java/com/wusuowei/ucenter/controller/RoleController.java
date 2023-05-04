package com.wusuowei.ucenter.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.ucenter.model.po.Role;
import com.wusuowei.ucenter.model.po.UserRole;
import com.wusuowei.ucenter.service.RoleService;
import com.wusuowei.ucenter.service.UserRoleService;
import com.wusuowei.ucenter.utils.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author lgy
 */
@RestController
@RequestMapping("/role")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @Autowired
    private UserRoleService userRoleService;

    // 新增或者更新
 //   @RequiresAuthentication
    @GetMapping("/{id}")
    public R findOne(@PathVariable Integer id) {
        return R.ok().setData(roleService.getById(id));
    }

 //   @RequiresAuthentication
    @PreAuthorize("hasRole('admin')")
    @GetMapping
    public R findAll(Authentication authentication) {
        System.out.println(authentication);
        return R.ok().setData(roleService.list());
    }

 //  @RequiresAuthentication
    @GetMapping("/page")
    public R findPage(@RequestParam String name,
                      @RequestParam Integer pageNum,
                      @RequestParam Integer pageSize) {
        QueryWrapper<Role> queryWrapper = new QueryWrapper<>();
        queryWrapper.like("name", name);
        queryWrapper.orderByAsc("id");
        return R.ok().setData(roleService.page(new Page<>(pageNum, pageSize), queryWrapper));
    }

  //  @RequiresRoles(value = {"admin","vip"},logical = Logical.OR)
    @PostMapping
    public R save(@RequestBody Role role) {
        roleService.saveOrUpdate(role);
        return R.ok();
    }

  //  @RequiresRoles("admin")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        long count = userRoleService.count(new LambdaQueryWrapper<UserRole>().eq(UserRole::getRoleId, id));
        if(count>0){
            return R.error("无法删除，该角色还有绑定的用户");
        }
        roleService.removeById(id);
        return R.ok();
    }

   // @RequiresRoles("admin")
    @DeleteMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids) {
        long count = userRoleService.count(new LambdaQueryWrapper<UserRole>().in(UserRole::getRoleId, ids));
        if(count>0){
            return R.error("无法删除，该角色还有绑定的用户");
        }
        roleService.removeByIds(ids);
        return R.ok();
    }

    /**
     * 绑定角色和菜单的关系
     * @param roleId 角色id
     * @param menuIds 菜单id数组
     * @return
     */
  //  @RequiresRoles("admin")
    @PostMapping("/roleMenu/{roleId}")
    public R roleMenu(@PathVariable Integer roleId, @RequestBody List<Integer> menuIds) {
        roleService.setRoleMenu(roleId, menuIds);
        return R.ok();
    }

   // @RequiresAuthentication
    @GetMapping("/roleMenu/{roleId}")
    public R getRoleMenu(@PathVariable Integer roleId) {
        return R.ok().setData(roleService.getRoleMenu(roleId));
    }

}

