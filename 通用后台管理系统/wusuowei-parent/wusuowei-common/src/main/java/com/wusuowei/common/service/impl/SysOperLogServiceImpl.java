package com.wusuowei.common.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.wusuowei.common.mapper.SysOperLogMapper;
import com.wusuowei.common.model.po.SysOperLog;
import com.wusuowei.common.service.ISysOperLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * <p>
 * 操作日志记录 服务实现类
 * </p>
 *
 * @author LGY
 */
@Slf4j
@Service
public class SysOperLogServiceImpl extends ServiceImpl<SysOperLogMapper, SysOperLog> implements ISysOperLogService {
    @Autowired
    private SysOperLogMapper testMapper;

    @Override
    public int saveLog(SysOperLog sysLog) {

        return testMapper.insert(sysLog);
    }
}
