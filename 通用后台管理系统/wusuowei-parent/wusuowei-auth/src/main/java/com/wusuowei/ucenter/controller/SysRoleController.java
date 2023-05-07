package com.wusuowei.ucenter.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.ucenter.model.po.SysRole;
import com.wusuowei.ucenter.model.po.SysUserRole;
import com.wusuowei.ucenter.model.vo.PageRoleVo;
import com.wusuowei.ucenter.service.ISysRoleService;
import com.wusuowei.ucenter.service.ISysUserRoleService;
import com.wusuowei.ucenter.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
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
@Slf4j
//@PreAuthorize("isAuthenticated()")
@RestController
@RequestMapping("/role")
public class SysRoleController {

    @Autowired
    private ISysRoleService roleService;

    @Autowired
    private ISysUserRoleService userRoleService;

    // 新增或者更新
    @GetMapping("/{id}")
    public R findOne(@PathVariable Integer id) {
        return R.ok().setData(roleService.getById(id));
    }

    @GetMapping
    public R findAll(Authentication authentication) {
        System.out.println(authentication);
        return R.ok().setData(roleService.list());
    }

    @GetMapping("/page")
    public R findPage(PageRoleVo pagequery) {
        LambdaQueryWrapper<SysRole> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByAsc(SysRole::getId);
        //系统模块
        queryWrapper.like(StringUtils.isNotBlank(pagequery.getRoleName()),SysRole::getName,pagequery.getRoleName());
        //操作人员
        queryWrapper.like(StringUtils.isNotBlank(pagequery.getRoleKey()),SysRole::getRoleKey,pagequery.getRoleKey());
        //时间
        queryWrapper.ge(StringUtils.isNotBlank(pagequery.getStartTime()),SysRole::getCreateTime,pagequery.getStartTime());
        queryWrapper.le(StringUtils.isNotBlank(pagequery.getEndTime()),SysRole::getCreateTime,pagequery.getEndTime());
        return R.ok().setData(roleService.page(new Page<>(pagequery.getPageNum(), pagequery.getPageSize()), queryWrapper));
    }

    @PreAuthorize("hasAnyRole('admin','vip')")
    @PostMapping
    public R save(@RequestBody SysRole role) {
        roleService.saveOrUpdate(role);
        return R.ok();
    }

    @PreAuthorize("hasRole('admin')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        long count = userRoleService.count(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getRoleId, id));
        if(count>0){
            return R.error("无法删除，该角色还有绑定的用户");
        }
        roleService.removeById(id);
        return R.ok();
    }

    @PreAuthorize("hasRole('admin')")
    @DeleteMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids) {
        long count = userRoleService.count(new LambdaQueryWrapper<SysUserRole>().in(SysUserRole::getRoleId, ids));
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
    @PreAuthorize("hasRole('admin')")
    @PostMapping("/roleMenu/{roleId}")
    public R roleMenu(@PathVariable Integer roleId, @RequestBody List<Integer> menuIds) {
        roleService.setRoleMenu(roleId, menuIds);
        return R.ok();
    }

    @GetMapping("/roleMenu/{roleId}")
    public R getRoleMenu(@PathVariable Integer roleId) {
        return R.ok().setData(roleService.getRoleMenu(roleId));
    }

}

