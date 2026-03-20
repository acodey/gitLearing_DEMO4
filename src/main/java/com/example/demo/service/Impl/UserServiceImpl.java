package com.example.demo.service.Impl;

import com.example.demo.entity.Stu;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public List<Stu> listAll() {
        return userMapper.findAll();
    }

    @Override
    public Stu getById(Integer id) {
        return userMapper.findById(id);
    }
}
