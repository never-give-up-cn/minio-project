package com.wusuowei.common.service;

import com.wusuowei.common.model.po.SysOperLog;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * <p>
 * 操作日志记录 服务类
 * </p>
 *
 * @author LGY
 * @since 2023-05-06
 */
public interface ISysOperLogService extends IService<SysOperLog> {
    int saveLog(SysOperLog sysLog);
}
