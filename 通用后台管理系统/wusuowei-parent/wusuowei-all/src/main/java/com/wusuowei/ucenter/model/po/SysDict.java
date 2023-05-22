package com.wusuowei.ucenter.model.po;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;


@Data
@TableName("sys_dict")
public class SysDict {

    private String name;
    private String value;
    private String type;

}
