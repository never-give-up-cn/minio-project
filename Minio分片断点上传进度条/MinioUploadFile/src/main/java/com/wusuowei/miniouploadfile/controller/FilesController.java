package com.wusuowei.miniouploadfile.controller;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.wusuowei.miniouploadfile.model.Files;
import com.wusuowei.miniouploadfile.service.FilesService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author LGY
 */
@Slf4j
@RestController
@RequestMapping("files")
public class FilesController {

    @Autowired
    private FilesService  filesService;

    // 新增或者更新
    @PostMapping
    public boolean save(@RequestBody Files files) {
        return filesService.saveOrUpdate(files);
    }

    @DeleteMapping("/{id}")
    public Boolean delete(@PathVariable Integer id) {
        return filesService.removeById(id);
    }

    @PostMapping("/del/batch")
    public boolean deleteBatch(@RequestBody List<Integer> ids) {
        return filesService.removeByIds(ids);
    }

    @GetMapping
    public List<Files> findAll() {
        return filesService.list();
    }

    @GetMapping("/{id}")
    public Files findOne(@PathVariable Integer id) {
        return filesService.getById(id);
    }

    @GetMapping("/page")
    public Page<Files> findPage(@RequestParam Integer pageNum,
            @RequestParam Integer pageSize) {
            QueryWrapper<Files> queryWrapper = new QueryWrapper<>();
            queryWrapper.orderByAsc("id");

        return filesService.page(new Page<>(pageNum, pageSize), queryWrapper);
    }




}
