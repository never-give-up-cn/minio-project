package com.wusuowei.common.listener;

import com.wusuowei.common.model.po.SysOperLog;
import com.wusuowei.common.service.ISysOperLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * @author wangzhenjun
 * @date 2022/10/25 15:22
 */
@Slf4j
@Component
public class MyEventListener {

    @Autowired
    private ISysOperLogService sysOperLogService;

    // 开启线程池异步
    @Async("asyncExecutor")
    // 开启监听
    @EventListener(SysOperLog.class)
    public void saveSysLog(SysOperLog event) {
        log.info("=====即将异步保存到数据库======");
        sysOperLogService.saveLog(event);
    }

}
