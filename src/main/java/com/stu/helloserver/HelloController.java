package com.stu.helloserver;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

// 标识这是一个REST风格的控制器
@RestController
public class HelloController {

    // 定义GET请求接口，路径为/hello
    @GetMapping("/hello")
    public String hello() {
        return "Hello Spring Boot 3.x!";
    }
}