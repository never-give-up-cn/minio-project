package com.wusuowei.system.exception;


import com.wusuowei.system.utils.RespEnum;
import lombok.Getter;

/**
 * 自定义异常
 */
@Getter
public class ServiceException extends RuntimeException {
    private int code;

    public ServiceException(int code, String msg) {
        super(msg);
        this.code = code;
    }
    public ServiceException(String msg) {
        super(msg);
        this.code = 500;
    }
    public ServiceException(RespEnum respEnum){
        super(respEnum.getMessage());
        this.code = respEnum.getCode();
    }
}