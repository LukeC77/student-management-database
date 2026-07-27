package com.yifan.student.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableLogic;

import java.time.LocalDateTime;

@TableName("student")
public class Student {

    @TableId(type = IdType.AUTO)
    private Long id;//学生ID（自动生成，主键）
    private String studentNumber; // 学生学号, Not NULL, Unique
    private String name;//学生姓名 Not NULL 
    private Integer age;//学生年龄
    private Boolean isMale; //学生性别
    private String className;
    @TableLogic
    private Integer deleted; //逻辑删除标记，0表示未删除，1表示已删除。Not NULL, Default 0
    private LocalDateTime createTime; //记录创建时间，Not NULL, Default CURRENT_TIMESTAMP
    private LocalDateTime updateTime; //记录更新时间，Not NULL, Default CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP


    public Student() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Integer getDeleted() {
        return deleted;
    }

    public void setDeleted(Integer deleted) {
        this.deleted = deleted;
    }

    public LocalDateTime getCreateTime() {
        return createTime;
    }

    public void setCreateTime(LocalDateTime createTime) {
        this.createTime = createTime;
    }

    public LocalDateTime getUpdateTime() {
        return updateTime;
    }

    public void setUpdateTime(LocalDateTime updateTime) {
        this.updateTime = updateTime;
    }
}
