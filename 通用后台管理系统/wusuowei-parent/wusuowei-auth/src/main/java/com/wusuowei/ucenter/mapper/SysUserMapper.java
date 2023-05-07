package com.wusuowei.ucenter.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.ucenter.model.po.SysUser;
import com.wusuowei.ucenter.model.vo.UserPasswordVo;
import org.apache.ibatis.annotations.Param;

/**
 * <p>
 *  Mapper 接口
 * </p>
 *
 * @author LGY
 */
public interface SysUserMapper extends BaseMapper<SysUser> {

    Page<SysUser> findPage(Page<SysUser> page, @Param("username") String username, @Param("email") String email, @Param("address") String address);


    int updatePassword(UserPasswordVo userPasswordVo);
}
