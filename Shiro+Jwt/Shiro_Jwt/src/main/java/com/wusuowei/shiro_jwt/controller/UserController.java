package com.wusuowei.shiro_jwt.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.shiro_jwt.model.po.User;
import com.wusuowei.shiro_jwt.model.po.UserRole;
import com.wusuowei.shiro_jwt.service.UserService;
import com.wusuowei.shiro_jwt.utils.R;
import com.wusuowei.shiro_jwt.utils.RedisUtil;
import com.wusuowei.shiro_jwt.utils.SpringContextUtils;
import lombok.extern.slf4j.Slf4j;
import org.apache.shiro.authz.annotation.RequiresAuthentication;
import org.apache.shiro.authz.annotation.RequiresRoles;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 用户表 前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@RestController
@RequestMapping("user")
public class UserController {

    @Autowired
    private UserService userService;

//    private RedisUtil redisUtil;
//    @PostConstruct
//    public void init(){
//
//    }


    @RequiresAuthentication
    @GetMapping("/test")
    public R test(){
        return R.ok("test");
    }

    @RequiresRoles("admin")
    @GetMapping("/admin")
    public R admin(){
        return R.ok("admin");
    }

    @GetMapping("/test2")
    public String test2(){
        RedisUtil redisUtil  = (RedisUtil) SpringContextUtils.getBean(RedisUtil.class);
        System.out.println(redisUtil.get("1"));
        return "test";
    }
    /**
     * @description 新增和修改
     * @param user 使用者
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:10
     */
    @PostMapping
    public R save(@RequestBody User user) {
        // 新增或者更新
        userService.saveOrUpdate(user);
        UserRole userRole = new UserRole();

        userRole.setUserId(String.valueOf(user.getId()));
       // userRole.setRoleId(Long.valueOf(user.getRole()));
        //把原来的关系删了
       // userRoleService.remove(new LambdaQueryWrapper<UserRole>().eq(UserRole::getUserId,userRole.getUserId()));
        //在进行添加
       // userRoleService.save(userRole);

        return R.ok();
    }


    /**
     * @description 查询所有用户
     *
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:10
     */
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

    /**
     * @description 批量删除
     * @param ids
     * @return {@link R }
     * @author LGY
     * @date 2023/03/24 21:10
     */
    @PostMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids) {
        userService.removeBatchByIds(ids);
        return R.ok();
    }

    /**
     * @description 查找页面
     * @param pageNum 书籍页码
     * @param pageSize 页面大小
     * @param username 用户名
     * @param email 电子邮件
     * @param address 住址
     * @return {@link Map }<{@link String }, {@link Object }>
     * @author LGY
     * @date 2023/03/24 21:11
     */
    @RequiresRoles("admin")
    @GetMapping("/page")
    public Map<String, Object> findPage(@RequestParam Integer pageNum,
                                        @RequestParam Integer pageSize,
                                        @RequestParam(required = false) String username,
                                        @RequestParam(required = false) String email,
                                        @RequestParam(required = false) String address,
                                        HttpServletResponse response) {
        String refreshToken = response.getHeader("refreshToken");
        Page<User> page = userService.findPage(new Page<>(pageNum, pageSize), username, email, address);
        return R.ok().setData(page);
    }


}
