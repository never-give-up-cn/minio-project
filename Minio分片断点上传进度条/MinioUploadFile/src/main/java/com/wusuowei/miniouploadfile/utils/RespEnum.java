package com.wusuowei.miniouploadfile.utils;

public enum RespEnum {


    UPLOADSUCCESSFUL(1, "上传成功"),
    UPLOADING(2, "上传中"),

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
