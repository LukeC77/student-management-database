package com.yifan.student.service.impl;

import java.util.Map;

import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.ArrayList;

import com.yifan.student.entity.Student;
import com.yifan.student.service.StudentService;

import com.yifan.student.dto.StudentCreateDTO;
import com.yifan.student.dto.StudentUpdateDTO;
/**
 * 学生信息服务的内存实现。
 *
 * 当前实现使用 {@link java.util.HashMap} 保存学生数据，并通过自增 ID 生成学生主键。
 * 数据仅保存在应用内存中，应用重启后会丢失，适用于学习、演示或临时测试场景。
 */
@Service
public class StudentServiceImpl implements StudentService {
    private final Map<Long, Student> studentMap = new HashMap<>();
    private Long nextId = 1L;

    @Override
    public Student create(StudentCreateDTO dto) {
        Student student = new Student();

        student.setId(nextId++);
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setGender(dto.getGender());
        
        studentMap.put(student.getId(), student);
        return student;
    }

    @Override
    public List<Student> listAll() {
        return new ArrayList<>(studentMap.values());
    }

    @Override
    public Student getById(Long id) {
        return studentMap.get(id);
    }

    /**
     * 使用传入的学生信息覆盖已有学生的姓名、年龄和性别。
     */
    @Override
    public Student update(Long id, StudentUpdateDTO dto) {
        Student old = getById(id);

        if (old == null) {
            return null;
        }

        old.setAge(dto.getAge());
        old.setGender(dto.getGender());
        old.setName(dto.getName());
        return old;
    }

    @Override
    public boolean delete(Long id) {
        return studentMap.remove(id) != null;
    }
}
