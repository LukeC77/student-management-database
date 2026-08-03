package com.yifan.student.service;

import com.yifan.student.entity.Student;
import java.util.List;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yifan.student.dto.StudentCreateDTO;
import com.yifan.student.dto.StudentUpdateDTO;

/**
 * 学生信息服务接口。定义学生信息的创建、查询、更新和删除等业务操作。
 */
public interface StudentService {
    /**
     * 创建学生信息。
     *
     * @param dto 待创建的学生信息数据传输对象，包含学生姓名、年龄和性别
     * @return 创建后的学生信息，包含生成的学生 ID
     */
    Student create(StudentCreateDTO dto);

    /**
     * 查询全部学生信息。
     *
     * @return 学生信息列表；没有数据时返回空列表
     */
    List<Student> listAll();

    /**
     * 查询指定学生信息。
     *
     * @param name 学生姓名，支持模糊查询，可为空
     * @param className 班级名称，支持模糊查询，可为空
     * @return 学生信息列表；没有数据时返回空列表
     */   
    List<Student> search(String name, String className);

    /**
     * 分页查询指定学生信息。
     *
     * @param pageNum 查询第几页，从 1 开始
     * @param pageSize 每页显示多少条数据
     * @param name 学生姓名，支持模糊查询，可为空
     * @param className 班级名称，支持模糊查询，可为空
     * @return 分页后的学生信息列表；没有数据时返回空列表
     */   
    Page<Student> page(
        int pageNum, // 查询第几页
        int pageSize, // 每页显示多少条数据
        String name,
        String className
    );

    /**
     * 根据 ID 查询学生信息。
     *
     * @param id 学生 ID
     * @return 对应的学生信息；不存在时返回 null
     */    
    Student getById(Long id);

    /**
     * 更新指定学生信息。
     *
     * @param id 学生 ID
     * @param dto 新的学生信息
     * @return 更新后的学生信息
     * 
     * 注意：如果指定 ID 的学生不存在，返回 null。
     */
    Student update(Long id, StudentUpdateDTO dto);

    /**
     * 根据 ID 删除学生信息。
     *
     * @param id 学生 ID
     * @return 删除成功返回 true；学生不存在返回 false
     */
    boolean delete(Long id);
}
