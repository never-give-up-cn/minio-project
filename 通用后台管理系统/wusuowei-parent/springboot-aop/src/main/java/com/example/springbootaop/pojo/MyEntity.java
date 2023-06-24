package com.example.springbootaop.pojo;

import com.example.springbootaop.annotation.EntityLog;
import lombok.Data;
import org.springframework.stereotype.Component;

@Data
@Component
@EntityLog("MyEntity")
public class MyEntity  {

    private String name;
    private Integer age;

}
