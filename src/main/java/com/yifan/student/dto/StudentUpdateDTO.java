package com.yifan.student.dto;

public class StudentUpdateDTO {
    private String name;//学生姓名
    private Integer age;//学生年龄
    private String gender; //学生性别

    public StudentUpdateDTO() {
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

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }
}
