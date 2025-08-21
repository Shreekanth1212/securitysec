package com.shree.controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.shree.Service.UserService;
import com.shree.entity.User;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/public")
public class TestController {

    @Autowired private UserService userService;

    @PostMapping("/usr")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        return userService.verify(user);
    }





@RequestMapping("/api/private")
public class PrivateController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello, secured world!";
    }
}}