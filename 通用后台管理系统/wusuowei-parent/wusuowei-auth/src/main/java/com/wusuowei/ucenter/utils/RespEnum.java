package com.wusuowei.ucenter.utils;

public enum RespEnum {

    UNAUTHENTICATEDERROR(401, "你没有认证"),
    UNAUTHORIZEDEDERROR(401, "你没有权限访问"),
    AUTHENTICATIONERROR(401,"身份验证失败"),


    CODE_IS_EMPTY(8001,"验证码为空"),
    CODE_ERROR(8002,"验证码错误"),
    USER_NOT_EXISTS(8003,"账号不存在"),
    ACCOUNT_OR_PASSWORD_ERROR(8004,"账号或密码错误"),
    ;

    private final Integer code;
    private final String message;

    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    RespEnum(Integer code, String message) {
        this.code = code;
        this.message = message;
    }
}
