package com.wusuowei.ucenter.model.vo;

import lombok.Data;

@Data
public class UserPasswordVo {
    private Integer id;
    private String username;
    private String password;
    private String newPassword;
}
