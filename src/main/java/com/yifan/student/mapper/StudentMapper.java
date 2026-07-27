package com.yifan.student.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yifan.student.entity.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface StudentMapper extends BaseMapper<Student> {

    @Select("""
            <script>
            SELECT COUNT(*)
            FROM student
            WHERE student_number = #{studentNumber}

            <if test="excludeId != null">
                AND id != #{excludeId}
            </if>
            
            </script>
            """)
    Long countOtherStudentByStudentNumber(
        String studentNumber,
        Long excludeId
    );
}

