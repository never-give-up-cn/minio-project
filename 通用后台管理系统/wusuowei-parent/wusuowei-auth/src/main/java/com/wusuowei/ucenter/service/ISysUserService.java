package com.wusuowei.ucenter.service;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.wusuowei.ucenter.model.po.SysUser;
import com.wusuowei.ucenter.model.vo.UserPasswordVo;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author LGY
 * @since 2023-04-19
 */
public interface ISysUserService extends IService<SysUser> {

    SysUser getUserByPass(String username, String md5Password);

    Page<SysUser> findPage(Page<SysUser> objectPage, String username, String email, String address);

    void updatePassword(UserPasswordVo userPasswordVo);
}
