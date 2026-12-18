package com.example.demo.controller;

import com.example.demo.entities.User;
import com.example.demo.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class ProjectController {

    @Autowired
    IUserService iUserService;

    @PostMapping()
    public void addUser(@RequestBody User user){
        iUserService.addUser(user);
    }

}
