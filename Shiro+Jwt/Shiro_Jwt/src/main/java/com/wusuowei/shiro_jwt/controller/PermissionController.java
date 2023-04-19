package com.wusuowei.shiro_jwt.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import org.springframework.web.bind.annotation.RestController;
import com.wusuowei.shiro_jwt.service.PermissionService;
import com.wusuowei.shiro_jwt.model.po.Permission;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@RestController
@RequestMapping("permission")
public class PermissionController {

    @Autowired
    private PermissionService  permissionService;

    // 新增或者更新
    @PostMapping
    public boolean save(@RequestBody Permission permission) {
        return permissionService.saveOrUpdate(permission);
    }

    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Integer id) {
        return permissionService.removeById(id);
    }

    @PostMapping("/del/batch")
    public boolean deleteBatch(@RequestBody List<Integer> ids) {
        return permissionService.removeByIds(ids);
    }

    @GetMapping
    public List<Permission> findAll() {
        return permissionService.list();
    }

    @GetMapping("/{id}")
    public Permission findOne(@PathVariable Integer id) {
        return permissionService.getById(id);
    }

    @GetMapping("/page")
    public Page<Permission> findPage(@RequestParam Integer pageNum,
            @RequestParam Integer pageSize) {
            QueryWrapper<Permission> queryWrapper = new QueryWrapper<>();
            queryWrapper.orderByAsc("id");

        return permissionService.page(new Page<>(pageNum, pageSize), queryWrapper);
    }




}
