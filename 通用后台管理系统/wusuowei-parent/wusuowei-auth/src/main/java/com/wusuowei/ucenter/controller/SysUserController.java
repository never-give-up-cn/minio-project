package com.wusuowei.ucenter.controller;


import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.ucenter.model.po.SysUser;
import com.wusuowei.ucenter.model.po.SysUserRole;
import com.wusuowei.ucenter.model.vo.UserPasswordVo;
import com.wusuowei.ucenter.service.ISysRoleService;
import com.wusuowei.ucenter.service.ISysUserRoleService;
import com.wusuowei.ucenter.service.ISysUserService;
import com.wusuowei.ucenter.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@PreAuthorize("isAuthenticated()")
@RestController
@RequestMapping("user")
public class SysUserController {
    @Autowired
    private ISysUserService userService;

    @Autowired
    private ISysUserRoleService userRoleService;

    @Autowired
    private ISysRoleService roleService;

    @PreAuthorize("hasAnyRole('admin','vip')")
    @GetMapping("/page")
    public Map<String, Object> findPage(@RequestParam Integer pageNum,
                                        @RequestParam Integer pageSize,
                                        @RequestParam(required = false) String username,
                                        @RequestParam(required = false) String email,
                                        @RequestParam(required = false) String address) {

        Page<SysUser> page = userService.findPage(new Page<>(pageNum, pageSize), username, email, address);
        List<SysUser> records = page.getRecords();
        List<SysUser> collect = records.stream().map(item -> {
            item.setRole(roleService.getRoles(String.valueOf(item.getId())));
            return item;
        }).collect(Collectors.toList());
        page.setRecords(collect);
        return R.ok().setData(page);
    }

    /**
     * @description 新增和修改
     * @param sysUser 使用者
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:10
     */
    //@Log(title = "用户模块",businessType = BusinessTypeEnum.INSERT)
    @PreAuthorize("hasAnyRole('admin','vip')")
    @Transactional
    @PostMapping
    public R save(@RequestBody SysUser sysUser) {
        // 新增或者更新
        //设置默认密码
        sysUser.setPassword(DigestUtils.md5DigestAsHex("123".getBytes()));
        userService.saveOrUpdate(sysUser);
        SysUserRole sysUserRole = new SysUserRole();

        sysUserRole.setUserId(String.valueOf(sysUser.getId()));

        if(sysUser.getRoleid()!=null){
            //把原来的关系删了
            userRoleService.remove(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId, sysUserRole.getUserId()));
            //在进行添加
            for (Integer roleid : sysUser.getRoleid()) {
                sysUserRole.setRoleId(String.valueOf(roleid));
                userRoleService.save(sysUserRole);
            }
        }
        return R.ok();
    }

    @PreAuthorize("hasRole('admin')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        userService.removeById(id);
        userRoleService.remove(new LambdaQueryWrapper<SysUserRole>().eq(SysUserRole::getUserId,id));
        return R.ok();
    }

    /**
     * @description 批量删除
     * @param ids
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:10
     */
    @PreAuthorize("hasRole('admin')")
    @DeleteMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids) {
        userService.removeBatchByIds(ids);
        userRoleService.remove(new LambdaQueryWrapper<SysUserRole>().in(SysUserRole::getUserId,ids));
        return R.ok();
    }

    /**
     * @description 根据用户名返回用户
     * @param username 用户名
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:09
     */
    @GetMapping("/username/{username}")
    public R getByUsername(@PathVariable String username) {
        LambdaQueryWrapper<SysUser> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(SysUser::getUsername,username);
        SysUser one = userService.getOne(wrapper);
        return R.ok().setData(one);
    }

    @PostMapping("/password")
    public R password(@RequestBody UserPasswordVo userPasswordVo) {
        userPasswordVo.setPassword(DigestUtils.md5DigestAsHex(userPasswordVo.getPassword().getBytes()));
        userPasswordVo.setNewPassword(DigestUtils.md5DigestAsHex(userPasswordVo.getNewPassword().getBytes()));
        try {
            userService.updatePassword(userPasswordVo);
        } catch (Exception e) {
            return R.error("原密码错误");
        }
        return R.ok();
    }

}
