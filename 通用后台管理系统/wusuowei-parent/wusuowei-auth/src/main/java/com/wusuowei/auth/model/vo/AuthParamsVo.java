package com.wusuowei.auth.model.vo;

import com.wusuowei.ucenter.model.po.SysRole;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


/**
 * @description 前端统一认证入口后统一提交的数据
 * @author LGY
 * @date 2023/03/31 17:19
 * @version 1.0.0
 */
@Data
public class AuthParamsVo {

    private String username; //用户名
    private String password; //域  用于扩展
    private String phonenumber;//手机号
    private String checkcode;//验证码
    private String checkcodekey;//验证码key
    private String unionId;//微信个人id
    private String email;//邮箱登录
    private String authType; // 认证的类型   password:用户名密码模式类型   sms:短信模式类型    email:邮箱    wx:微信  gitee:gitee
    private Map<String, Object> payload = new HashMap<>();//附加数据，作为扩展，不同认证类型可拥有不同的附加数据。如认证类型为短信时包含smsKey : sms:3d21042d054548b08477142bbca95cfa; 所有情况下都包含clientId

    private Integer id;
    private String nickname;
    private Integer sex;
    private String address;
    private String avatarUrl;
    private Boolean isDelete;
    private String status;
    private LocalDateTime loginTime;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
    private List<SysRole> role;
    private List<Integer> roleid;
}
