package com.example.demo.service;

import com.example.demo.entity.Stu;
import org.apache.catalina.User;

import java.util.List;

public interface UserService {
    List<Stu> listAll();
    Stu getById(Integer id);
}
