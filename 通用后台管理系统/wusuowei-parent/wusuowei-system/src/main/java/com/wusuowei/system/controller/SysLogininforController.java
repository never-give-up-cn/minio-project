package com.wusuowei.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.common.model.po.SysLogininfor;
import com.wusuowei.system.model.vo.PageLogininforVo;
import com.wusuowei.system.service.ISysLogininforService;
import com.wusuowei.system.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * <p>
 * 系统访问记录 前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@RestController
//@Api(value = "管理接口",tags = "管理接口")
@RequestMapping("/log/logininfor")
public class SysLogininforController {

    @Autowired
    private ISysLogininforService sysLogininforService;

    @DeleteMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids) {
        sysLogininforService.removeByIds(ids);
        return R.ok();
    }


    @GetMapping("/page")
    public R findPage(PageLogininforVo pagequery) {

        LambdaQueryWrapper<SysLogininfor> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.orderByAsc(SysLogininfor::getId);
        //系统模块
        queryWrapper.like(StringUtils.isNotBlank(pagequery.getLocaltion()),SysLogininfor::getLoginLocation,pagequery.getLocaltion());
        //操作人员
        queryWrapper.like(StringUtils.isNotBlank(pagequery.getUserName()),SysLogininfor::getUserName,pagequery.getUserName());
        //操作类型
        queryWrapper.eq(StringUtils.isNotBlank(pagequery.getStatus()),SysLogininfor::getStatus,pagequery.getStatus());
        //状态
        queryWrapper.eq(StringUtils.isNotBlank(pagequery.getStatus()),SysLogininfor::getStatus,pagequery.getStatus());
        //时间
        queryWrapper.ge(StringUtils.isNotBlank(pagequery.getStartTime()),SysLogininfor::getLoginTime,pagequery.getStartTime());
        queryWrapper.le(StringUtils.isNotBlank(pagequery.getEndTime()),SysLogininfor::getLoginTime,pagequery.getEndTime());


        return R.ok().setData(sysLogininforService.page(new Page<>(pagequery.getPageNum(), pagequery.getPageSize()), queryWrapper));
    }





}
