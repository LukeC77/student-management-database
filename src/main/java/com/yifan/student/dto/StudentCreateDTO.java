package com.yifan.student.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StudentCreateDTO {

    @NotBlank(message = "学生编号不能为空")
    @Size(max = 50, message = "学生编号长度不能超过50个字符")
    private String studentNumber; // 学生学号, Not NULL, Unique

    @NotBlank(message = "学生姓名不能为空")
    @Size(max = 50, message = "学生姓名长度不能超过50个字符")
    private String name;//学生姓名

    // 虽然数据库中允许NULL, 但这里为了简化逻辑，要求年龄不为空
    @NotNull(message = "学生年龄不能为空") 
    @Min(value = 1, message = "学生年龄不能小于1")
    @Max(value = 150, message = "学生年龄不能大于150")
    private Integer age;//学生年龄

    // 虽然数据库中允许NULL, 但这里为了简化逻辑，要求性别不为空
    @NotNull(message = "学生性别不能为空")
    private Boolean isMale; //学生性别

    @Size(max = 100, message = "班级名称长度不能超过100个字符")
    private String className; //学生班级

    public StudentCreateDTO() {
    }

    public String getStudentNumber() {
        return studentNumber;
    }

    public void setStudentNumber(String studentNumber) {
        this.studentNumber = studentNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Boolean getIsMale() {
        return isMale;
    }

    public void setIsMale(Boolean isMale) {
        this.isMale = isMale;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }
}
