package com.yifan.student.controller;

import org.springframework.web.bind.annotation.*;
import com.yifan.student.entity.Student; // 导入 Student 类，这样我们就可以在这个控制器中使用 Student 对象了。
import com.yifan.student.service.StudentService; // 导入 StudentService 类，这样我们就可以在这个控制器中使用 StudentService 对象了。
import com.yifan.student.dto.StudentCreateDTO; // 导入 StudentCreateDTO 类，这样我们就可以在这个控制器中使用 StudentCreateDTO 对象了。
import com.yifan.student.vo.StudentVO; // 导入 StudentVO 类，这样我们就可以在这个控制器中使用 StudentVO 对象了。
import com.yifan.student.dto.StudentUpdateDTO; // 导入 StudentUpdateDTO 类，这样我们就可以在这个控制器中使用 StudentUpdateDTO 对象了。
import com.yifan.student.common.Result; // 导入 Result 类，这样我们就可以在这个控制器中使用 Result 对象了。

import java.util.List; // 导入 List 类，这样我们就可以在这个控制器中使用 List 对象了。
import java.util.stream.Collectors; // 导入 Collectors 类，这样我们就可以在这个控制器中使用 Collectors.toList() 方法了。

import jakarta.validation.Valid; // 导入 Valid 注解，这样我们就可以在这个控制器中使用 @Valid 注解了。

@RestController
@RequestMapping("/students") // 这个注解表示这个控制器的所有请求路径都会以 /students 开头。
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    private StudentVO convertToVO(Student student) {
        StudentVO vo = new StudentVO();
        vo.setId(student.getId());
        vo.setStudentNumber(student.getStudentNumber());
        vo.setName(student.getName());
        vo.setAge(student.getAge());
        vo.setIsMale(student.getIsMale());
        vo.setClassName(student.getClassName());
        return vo;
    }

    private List<StudentVO> convertToVOList(List<Student> students) {
        return students.stream()
                .map(student -> convertToVO(student))
                .collect(Collectors.toList());
    }



    @GetMapping
    public Result<List<StudentVO>> listAllStudents() {
        List<Student> students = studentService.listAll();
        List<StudentVO> studentVOs = convertToVOList(students);
        return Result.success(studentVOs);
    }

    @PostMapping
    public Result<StudentVO> create(@Valid @RequestBody StudentCreateDTO dto) {
        Student student = studentService.create(dto);

        if (student == null) {
            return Result.fail("failed to create student, " +
                "student number may already exist");
        }

        StudentVO studentVO = convertToVO(student);
        return Result.success(studentVO);

    }

    @GetMapping("/{id}")
    public Result<StudentVO> getById(@PathVariable Long id) {
        Student student = studentService.getById(id);
        if (student == null) {
            return Result.fail("student not found");
        }
        StudentVO studentVO = convertToVO(student);
        return Result.success(studentVO);
    }

    @PutMapping("/{id}")
    public Result<StudentVO> update(@PathVariable Long id, 
                                    @Valid @RequestBody StudentUpdateDTO dto) {
        Student student = studentService.update(id, dto);
        if (student == null) {
            return Result.fail("student not found");
        }

        StudentVO studentVO = convertToVO(student);
        return Result.success(studentVO);
    }

    @DeleteMapping("/{id}")
    public Result<Boolean> delete(@PathVariable Long id) {
        boolean deleted = studentService.delete(id);
        if (deleted) {
            return Result.success(true);
        } else {
            return Result.fail("student not found");
        }
    }


}
