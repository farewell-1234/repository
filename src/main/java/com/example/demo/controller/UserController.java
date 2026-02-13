package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import com.example.demo.util.Result;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/login")
    public Result<User> login(@RequestBody User user) {
        return Result.success(userService.login(user.getUsername(), user.getPassword()));
    }

    @PostMapping("/add")
    public Result<User> add(@RequestBody User user) {
        return Result.success(userService.save(user));
    }

    @GetMapping("/list")
    public Result<List<User>> list() {
        return Result.success(userService.findAll());
    }
}