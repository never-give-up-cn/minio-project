package com.wusuowei.springboot.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.springboot.model.po.User;
import com.wusuowei.springboot.service.UserService;
import com.wusuowei.springboot.utils.R;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@RestController
@Api(value = "管理接口", tags = "用户管理接口")
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

    // 新增和修改
    @PostMapping
    public R save(@RequestBody User user) {
        // 新增或者更新
        userService.saveOrUpdate(user);
        return R.ok();
    }

    // 查询所有数据
    @GetMapping
    public R findAll() {
        List<User> all = userService.list();
        return R.ok().setData(all);
    }

    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        userService.removeById(id);
        return R.ok();
    }

    @PostMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids){
        userService.removeBatchByIds(ids);
        return R.ok();
    }
    @GetMapping("/page")
    public Map<String, Object> findPage(@RequestParam Integer pageNum,
                                        @RequestParam Integer pageSize,
                                        @RequestParam(required = false) String username,
                                        @RequestParam(required = false) String email,
                                        @RequestParam(required = false) String address) {

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        if (!"".equals(username)) {
            queryWrapper.like("username", username);
        }
        if (!"".equals(email)) {
            queryWrapper.like("email", email);
        }
        if (!"".equals(address)) {
            queryWrapper.like("address", address);
        }
        queryWrapper.orderByDesc("id");

        Page<User> page = userService.page(new Page<User>(pageNum, pageSize),queryWrapper);
        long total = page.getTotal();
        Map<String, Object> res = new HashMap<>();
        res.put("data", page.getRecords());
        res.put("total", total);
        return R.ok(res);
    }
}
