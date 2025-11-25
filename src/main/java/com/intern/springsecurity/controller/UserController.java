package com.intern.springsecurity.controller;

import com.intern.springsecurity.model.User;
import com.intern.springsecurity.repo.UserRepo;
import com.intern.springsecurity.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }


    @PostMapping("/login")
    public String login(@RequestBody User user){
        return userService.verify(user);
    }
}
