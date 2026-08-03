package com.yifan.student.service.impl;

import org.apache.ibatis.jdbc.SQL;
import org.springframework.stereotype.Service;

import java.util.List;


import com.yifan.student.entity.Student;
import com.yifan.student.service.StudentService;

import com.yifan.student.dto.StudentCreateDTO;
import com.yifan.student.dto.StudentUpdateDTO;

import com.yifan.student.mapper.StudentMapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import com.yifan.student.common.BusinessException;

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
            throw new BusinessException("student number already exists");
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

    @Override
    public List<Student> search(String name, String className) {
        // 创建 LambdaQueryWrapper,这是 MyBatis-Plus 的查询条件构造器
        // 可以理解为：SQL 条件构造器
        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();

        wrapper.like(
            name != null && !name.isEmpty(), // 是否添加这个条件。如果是true, 就会添加这个条件进SQL查询；如果是false, 就不会添加这个条件。
            Student::getName, // 指定数据库表中的哪个字段
            name // 查询什么内容
        );

        wrapper.eq(
            className != null && !className.isEmpty(),
            Student::getClassName,
            className
        );

        return studentMapper.selectList(wrapper);
    }

    @Override
    public Page<Student> page(int pageNum, int pageSize, String name,
        String className
    ) {
        // 创建分页对象，指定当前页码和每页显示的记录数
        Page<Student> page = new Page<>(pageNum, pageSize);

        LambdaQueryWrapper<Student> wrapper = new LambdaQueryWrapper<>();

        wrapper.like(
            name != null && !name.isEmpty(),
            Student::getName,
            name
        );

        wrapper.eq(
            className != null && !className.isEmpty(),
            Student::getClassName,
            className
        );


        return studentMapper.selectPage(page, wrapper);
    }

    // selectById返回student对象，如果没有找到则返回null。
    @Override
    public Student getById(Long id) {
        Student student = studentMapper.selectById(id); // 使用 MyBatis 的 Mapper 查询数据。 
        if (student == null) {
            throw new BusinessException("student not found"); // 学生不存在，抛出业务异常
        }
        return student; 
    }

    /**
     * 使用传入的学生信息覆盖已有学生的姓名、年龄和性别。
     */
    @Override
    public Student update(Long id, StudentUpdateDTO dto) {
        Student old = getById(id);

        if (old == null) {
            throw new BusinessException("student not found"); // 学生不存在，抛出业务异常
        }

        if (studentNumberExists(dto.getStudentNumber(), id)) {
            throw new BusinessException("student number already exists"); // 学号已存在，抛出业务异常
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
        return studentMapper
                .countOtherStudentByStudentNumber(
                    studentNumber, 
                    excludeId
                ) > 0;    
    }
}
