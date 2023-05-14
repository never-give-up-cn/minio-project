package com.wusuowei.system.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.wusuowei.common.constant.CacheConstants;
import com.wusuowei.common.model.po.SysLogininfor;
import com.wusuowei.system.model.vo.PageOnlineVo;
import com.wusuowei.system.utils.R;
import com.wusuowei.system.utils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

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
@RequestMapping("/monitor/online")
public class SysOnlineController {


    @Autowired
    private RedisUtil redisUtil;


    @GetMapping("/page")
    public R findPage(PageOnlineVo pagequery) {
        Map<Object, Object> onlineMap = redisUtil.hmget(CacheConstants.LOGIN_TOKEN_KEY);
        Collection<Object> onlineUsers = onlineMap.values();
        List<SysLogininfor> collect = onlineUsers.stream().map(item -> {
            return (SysLogininfor) item;
        }).filter(item -> {
            boolean f1 = true, f2 = true;
            if (StringUtils.isNotBlank(pagequery.getLocaltion())) {
                f1 = pagequery.getLocaltion().equals(item.getLoginLocation());
            }
            if (StringUtils.isNotBlank(pagequery.getUserName())) {
                f2 = pagequery.getUserName().equals(item.getUserName());
            }
            return f1 & f2;
        }).collect(Collectors.toList());
        List<SysLogininfor> list = CollectionUtil.sub(collect, (pagequery.getPageNum() - 1) * pagequery.getPageSize(), pagequery.getPageNum()*pagequery.getPageSize());
        Map<String, Object> map = new HashMap<>();
        map.put("total",onlineUsers.size());
        map.put("records",list);
        return R.ok().setData(map);
    }

    @DeleteMapping("/{uid}")
    public R delete(@PathVariable String uid ) {
        redisUtil.hdel(CacheConstants.LOGIN_TOKEN_KEY,uid);
        redisUtil.hdel(CacheConstants.ACCESS_TOKEN_KEY,uid);
        return R.ok();
    }

}
