package com.wusuowei.shiro_jwt_vue.model.po;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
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
@ApiModel(value="Files", description="")
public class Files implements Serializable {

    private static final long serialVersionUID = 1L;

    @ApiModelProperty(value = "id")
    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    @ApiModelProperty(value = "文件名称")
    @TableField("name")
    private String name;

    @ApiModelProperty(value = "文件类型")
    @TableField("type")
    private String type;

    @ApiModelProperty(value = "文件大小(kb)")
    @TableField("size")
    private Long size;

    @ApiModelProperty(value = "下载链接")
    @TableField("url")
    private String url;

    @ApiModelProperty(value = "文件md5")
    @TableField("md5")
    private String md5;

    @TableLogic(value = "0",delval = "1")
    private Boolean isDelete;

    @ApiModelProperty(value = "是否禁用链接")
    @TableField("enable")
    private Boolean enable;


}
