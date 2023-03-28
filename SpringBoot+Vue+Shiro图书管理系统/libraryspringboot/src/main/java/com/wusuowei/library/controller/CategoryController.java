package com.wusuowei.library.controller;

import com.wusuowei.library.service.CategoryService;
import io.swagger.annotations.Api;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * <p>
 *  前端控制器
 * </p>
 *
 * @author lgy
 */
@Slf4j
@RestController
@Api(value = "图书分类管理接口",tags = "图书分类管理接口")
@RequestMapping("category")
public class CategoryController {

    @Autowired
    private CategoryService  categoryService;
}
