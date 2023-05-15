package com.wusuowei.common.model.po;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * <p>
 * 系统访问记录
 * </p>
 *
 * @author LGY
 */
@Data
@TableName("sys_logininfor")
//@ApiModel(value="SysLogininfor", description="系统访问记录")
public class SysLogininfor implements Serializable {

    private static final long serialVersionUID = 1L;

   // @ApiModelProperty(value = "访问ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

 //   @ApiModelProperty(value = "用户账号")
    @TableField("user_name")
    private String userName;

   // @ApiModelProperty(value = "登录IP地址")
    @TableField("ipaddr")
    private String ipaddr;

  //  @ApiModelProperty(value = "登录地点")
    @TableField("login_location")
    private String loginLocation;

 //   @ApiModelProperty(value = "浏览器类型")
    @TableField("browser")
    private String browser;

  //  @ApiModelProperty(value = "操作系统")
    @TableField("os")
    private String os;

  //  @ApiModelProperty(value = "登录状态（0成功 1失败）")
    @TableField("status")
    private String status;

  //  @ApiModelProperty(value = "提示消息")
    @TableField("msg")
    private String msg;

   // @ApiModelProperty(value = "访问时间")
    @TableField("login_time")
    private LocalDateTime loginTime;

    @TableField(exist = false)
    private String uid;
}
