package com.example.demo.entity;

import lombok.Data;

@Data
public class Stu {
    private Integer id;
    private String name;
    private String gender;
    private Integer age;
    // 对应数据库的 class_name 字段
    private String className;
}
