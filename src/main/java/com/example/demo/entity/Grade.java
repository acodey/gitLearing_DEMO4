package com.example.demo.entity;

import lombok.Data;

@Data
public class Grade {
    private Integer id;
    // 对应数据库的 student_id 字段
    private Integer studentId;
    private String subject;
    // 数据库是 DECIMAL，Java 建议用 Double 或 BigDecimal
    private Double score;
}