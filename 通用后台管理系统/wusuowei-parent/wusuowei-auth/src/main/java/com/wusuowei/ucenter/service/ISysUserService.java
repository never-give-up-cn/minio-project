package com.wusuowei.ucenter.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.wusuowei.ucenter.model.vo.PageUserVo;
import com.wusuowei.ucenter.model.vo.UserPasswordVo;
import com.wusuowei.ucenter.model.po.SysUser;

import java.util.List;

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

    void updatePassword(UserPasswordVo userPasswordVo);

    List<SysUser> findPage(PageUserVo pagequery);
}
