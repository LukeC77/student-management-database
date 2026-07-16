package com.yifan.student.controller; // 声明这个 HelloController 类属于 com.yifan.student.controller 这个包。

import org.springframework.web.bind.annotation.GetMapping; // 导入 GetMapping 注解，用于将 HTTP GET 请求映射到特定的方法上。
import org.springframework.web.bind.annotation.RestController; // 导入 RestController 注解，用于标识这是一个 REST 控制器。

@RestController // 这个注解告诉 Spring Boot 这是一个 REST 控制器，能够处理 HTTP 请求并返回 JSON 或其他格式的响应。
public class HelloController {
    @GetMapping("/hello") // 这个注解将 HTTP GET 请求映射到 /hello 路径上，当访问这个路径时，会调用下面的方法。
    public String sayHello() {
        return "Hello, World!"; // 返回给浏览器的内容
    }
}
