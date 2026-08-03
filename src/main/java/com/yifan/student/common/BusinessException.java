package com.yifan.student.common;

public class BusinessException extends RuntimeException {
// Business Exception 子类 继承 RuntimeException 父类

    public BusinessException(String message) {
        super(message); // 调用父类的构造方法，将异常信息传递给父类
    }
    
}
