package com.wusuowei.system.controller;

import com.wusuowei.common.annotation.Log;
import com.wusuowei.common.constant.BusinessTypeEnum;
import com.wusuowei.system.model.vo.PageOperLogVo;
import com.wusuowei.system.service.ISysOperLogService;
import com.wusuowei.system.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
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

    @PreAuthorize("hasRole('admin')")
    @Log(title = "操作日志", businessType = BusinessTypeEnum.DELETE)
    @DeleteMapping("/{operlogIds}")
    public R deleteBatch(@PathVariable List<String> operlogIds) {
        sysOperLogService.removeByIds(operlogIds);
        return R.ok();
    }

    @PreAuthorize("hasRole('admin')")
    @Log(title = "操作日志", businessType = BusinessTypeEnum.CLEAN)
    @DeleteMapping("/del/all")
    public R deleteAll() {
        return R.ok().setData(sysOperLogService.deleteAll());
    }


    @GetMapping("/page")
    public R findPage(PageOperLogVo pagequery) {
        return R.ok().setData(sysOperLogService.findPage(pagequery));
    }


}
