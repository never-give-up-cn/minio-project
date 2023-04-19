package com.wusuowei.shiro_jwt.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;

/**
 * <p>
 * 
 * </p>
 *
 * @author LGY
 */
@Data
@TableName("files")
public class Files implements Serializable {

    private static final long serialVersionUID = 1L;


    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;


    @TableField("name")
    private String name;


    @TableField("type")
    private String type;


    @TableField("size")
    private Long size;


    @TableField("url")
    private String url;

    @TableField("md5")
    private String md5;

    @TableField("is_delete")
    private Boolean delete;

    @TableField("enable")
    private Boolean enable;


}
