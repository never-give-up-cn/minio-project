package com.example.springbootaop.annotation;


import java.lang.annotation.*;

/**
 * 自定义操作日志记录注解
 * @author wangzhenjun
 * @date 2022/10/26 15:37
 */
@Target({ElementType.TYPE,ElementType.METHOD,ElementType.PARAMETER}) // 注解只能用于类
@Retention(RetentionPolicy.RUNTIME) // 修饰注解的生命周期
@Documented
public @interface EntityLog {

    String value() default "EntityLog";


}
