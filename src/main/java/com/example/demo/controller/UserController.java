package com.example.demo.controller;

import com.example.demo.entity.Stu;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/{id}")
    public Stu getById(@PathVariable int id){
        return userService.getById(id);
    }
}
