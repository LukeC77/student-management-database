package com.yifan.student.service.impl;

import org.springframework.stereotype.Service;

import java.util.List;


import com.yifan.student.entity.Student;
import com.yifan.student.service.StudentService;

import com.yifan.student.dto.StudentCreateDTO;
import com.yifan.student.dto.StudentUpdateDTO;

import com.yifan.student.mapper.StudentMapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
/**
 * 学生信息服务的内存实现。
 *
 * 当前实现使用 {@link java.util.HashMap} 保存学生数据，并通过自增 ID 生成学生主键。
 * 数据仅保存在应用内存中，应用重启后会丢失，适用于学习、演示或临时测试场景。
 */
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentMapper studentMapper;
    public StudentServiceImpl(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    // ===== Service 接口实现的方法 =====

    @Override
    public Student create(StudentCreateDTO dto) {

        // 判断学号是否已经存在
        if (studentNumberExists(dto.getStudentNumber(), null)) {
            return null; // 学号已存在，返回 null 表示创建失败
        }

        Student student = new Student();

        // student.setId(nextId++); // id是自动生成了，无需手动设置
        student.setStudentNumber(dto.getStudentNumber());
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setIsMale(dto.getIsMale());
        student.setClassName(dto.getClassName());

        studentMapper.insert(student); // 使用 MyBatis 的 Mapper 插入数据
        return student;
    }

    @Override
    public List<Student> listAll() {
        return studentMapper.selectList(null);
    }

    // selectById返回student对象，如果没有找到则返回null。
    @Override
    public Student getById(Long id) {
        return studentMapper.selectById(id); // 使用 MyBatis 的 Mapper 查询数据。 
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

        if (studentNumberExists(dto.getStudentNumber(), id)) {
            return null; // 学号已存在，返回 null 表示更新失败
        }

        //创建新的学生对象，并将传入的 DTO 中的属性覆盖到旧的学生对象中
        Student student = new Student();

        student.setId(id);
        student.setStudentNumber(dto.getStudentNumber());
        student.setName(dto.getName());
        student.setAge(dto.getAge());
        student.setIsMale(dto.getIsMale());
        student.setClassName(dto.getClassName());

        studentMapper.updateById(student); // 使用 MyBatis 的 Mapper 更新数据

        return studentMapper.selectById(id); // 返回更新后的学生对象
    }

    @Override
    public boolean delete(Long id) {
        return studentMapper.deleteById(id) > 0;
    }

    // ===== ServiceImpl 内部辅助方法 =====
    private boolean studentNumberExists(String studentNumber, Long excludeId) {
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Student::getStudentNumber, studentNumber)
               .ne(excludeId != null, Student::getId, excludeId); // 用于排除当前学生的 ID，避免在更新时误判
        return studentMapper.selectCount(wrapper) > 0;
    }
}
