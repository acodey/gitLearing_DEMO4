package com.example.demo;

import com.example.demo.mapper.UserMapper;
import org.junit.jupiter.api.Test;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;
import java.util.Map;

@SpringBootTest
//@MapperScan("com.example.demo.mapper")
class Demo4ApplicationTests {

    @Test
    void contextLoads() {
    }

    @Autowired
    private UserMapper userMapper;

    @Test
    void testTop3() {
        List<Map<String, Object>> results = userMapper.findTop3PerSubject();

        System.out.println("------- 每个科目排名前3的学生 -------");
        // 打印结果

    //    results.forEach(row -> {
    //        System.out.println("科目: " + row.get("subject") +
     //               " | 姓名: " + row.get("name") +
    //               " | 分数: " + row.get("score"));
     //   });
    }
}
