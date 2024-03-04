package com.wusuowei.system.model.po;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import com.wusuowei.common.web.domain.BaseEntity;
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
@TableName("sys_file_user")
public class SysFileUser extends BaseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer fileId;

    @TableField("user_id")
    private String userId;


}
