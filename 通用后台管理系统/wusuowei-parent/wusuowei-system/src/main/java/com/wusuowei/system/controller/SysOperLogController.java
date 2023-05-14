package com.wusuowei.system.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.common.model.po.SysOperLog;
import com.wusuowei.common.service.ISysOperLogService;
import com.wusuowei.system.model.vo.PageOperLogVo;
import com.wusuowei.system.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * <p>
 * 操作日志记录 前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@RestController
@RequestMapping("/log/operLog")
public class SysOperLogController {

    @Autowired
    private ISysOperLogService sysOperLogService;


    @DeleteMapping("/{operlogIds}")
    public R deleteBatch(@PathVariable List<String> operlogIds) {
        sysOperLogService.removeByIds(operlogIds);
        return R.ok();
    }


    @GetMapping("/page")
    public R findPage(PageOperLogVo pagequery) {

        LambdaQueryWrapper<SysOperLog> queryWrapper = new LambdaQueryWrapper<>();

        queryWrapper.orderByAsc(SysOperLog::getId);
        //系统模块
        queryWrapper.like(StringUtils.isNotBlank(pagequery.getTitle()),SysOperLog::getTitle,pagequery.getTitle());
        //操作人员
        queryWrapper.like(StringUtils.isNotBlank(pagequery.getOperName()),SysOperLog::getOperName,pagequery.getOperName());
        //操作类型
        queryWrapper.eq(StringUtils.isNotBlank(pagequery.getBusinessType()),SysOperLog::getBusinessType,pagequery.getBusinessType());
        //状态
        queryWrapper.eq(StringUtils.isNotBlank(pagequery.getStatus()),SysOperLog::getStatus,pagequery.getStatus());
        //时间
        queryWrapper.ge(StringUtils.isNotBlank(pagequery.getStartTime()),SysOperLog::getOperTime,pagequery.getStartTime());
        queryWrapper.le(StringUtils.isNotBlank(pagequery.getEndTime()),SysOperLog::getOperTime,pagequery.getEndTime());


        return R.ok().setData(sysOperLogService.page(new Page<>(pagequery.getPageNum(), pagequery.getPageSize()), queryWrapper));
    }




}
