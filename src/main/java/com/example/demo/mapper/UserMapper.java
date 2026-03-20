package com.example.demo.mapper;

import com.example.demo.entity.Stu;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface UserMapper {
    // 练习：每个科目分数前3的学生
    @Select("SELECT name, subject, score FROM (" +
            "  SELECT s.name, g.subject, g.score, " +
            "  ROW_NUMBER() OVER(PARTITION BY g.subject ORDER BY g.score DESC) as rn " +
            "  FROM student s " +
            "  JOIN grade g ON s.id = g.student_id " +
            ") t " +
            "WHERE rn <= 3 " +
            "ORDER BY subject, score DESC")
    List<Map<String, Object>> findTop3PerSubject();

    @Select("SELECT * FROM student")
    List<Stu> findAll();

    @Select("SELECT * FROM student WHERE id = #{id}")
    Stu findById(Integer id);
}
