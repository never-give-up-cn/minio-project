package com.wusuowei.generator.controller;

import com.wusuowei.generator.model.GenTable;
import com.wusuowei.generator.service.IGenTableColumnService;
import com.wusuowei.generator.service.IGenTableService;
import com.wusuowei.generator.util.R;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 代码生成 操作处理
 * 
 * @author ruoyi
 */
@RestController
@RequestMapping("/gen")
public class GenController
{
    @Autowired
    private IGenTableService genTableService;

    @Autowired
    private IGenTableColumnService genTableColumnService;

    /**
     * 查询数据库列表
     */
    @GetMapping("/db/list")
    public R dataList(GenTable genTable)
    {
        Map<String, Object> map = new HashMap<>();
        List<GenTable> list = genTableService.selectDbTableList(genTable);
        map.put("total",list.size());
        map.put("records",list);
        return R.ok().setData(map);
    }
}