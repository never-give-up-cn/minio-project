package com.wusuowei.system.controller;

import cn.hutool.core.collection.CollectionUtil;
import com.wusuowei.common.constant.CacheConstants;
import com.wusuowei.system.model.vo.PageOnlineVo;
import com.wusuowei.system.utils.R;
import com.wusuowei.system.utils.RedisUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    //    BeanMapUtil.mapToBean(onlineMap, SysLogininfor.class);
        List<Object> list = CollectionUtil.sub(onlineUsers, (pagequery.getPageNum() - 1) * pagequery.getPageSize(), pagequery.getPageNum()*pagequery.getPageSize());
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
