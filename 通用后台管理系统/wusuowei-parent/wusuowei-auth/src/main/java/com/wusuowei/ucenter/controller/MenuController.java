package com.wusuowei.ucenter.controller;


import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.wusuowei.ucenter.mapper.DictMapper;
import com.wusuowei.ucenter.model.po.Dict;
import com.wusuowei.ucenter.model.po.Menu;
import com.wusuowei.ucenter.service.MenuService;
import com.wusuowei.ucenter.utils.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@PreAuthorize("isAuthenticated()")
@RestController
@RequestMapping("/menu")
public class MenuController {
    @Autowired
    private MenuService menuService;

    @Autowired
    private DictMapper dictMapper;

    @GetMapping("/{id}")
    public R findOne(@PathVariable Integer id) {
        return R.ok().setData(menuService.getById(id));
    }

    @GetMapping
    public R findAll(@RequestParam(defaultValue = "") String name) {
        return R.ok().setData(menuService.findMenus(name));
    }

    @GetMapping("/ids")
    public R findAllIds() {
        return R.ok().setData(menuService.list().stream().map(Menu::getId).collect(Collectors.toList()));
    }

    // 新增或者更新
    @PreAuthorize("hasAnyRole('admin','vip')")
    @PostMapping
    public R save(@RequestBody Menu menu) {
        menuService.saveOrUpdate(menu);
        return R.ok();
    }

    @PreAuthorize("hasRole('admin')")
    @DeleteMapping("/{id}")
    public R delete(@PathVariable Integer id) {
        menuService.removeById(id);
        return R.ok();
    }

    @PreAuthorize("hasRole('admin')")
    @DeleteMapping("/del/batch")
    public R deleteBatch(@RequestBody List<Integer> ids) {
        menuService.removeByIds(ids);
        return R.ok();
    }

    @GetMapping("/icons")
    public R getIcons() {
        QueryWrapper<Dict> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("type", "icon");
        return R.ok().setData(dictMapper.selectList(queryWrapper));
    }

}

