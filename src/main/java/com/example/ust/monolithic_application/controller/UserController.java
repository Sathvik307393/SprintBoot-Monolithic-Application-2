package com.example.ust.monolithic_application.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;
import com.example.ust.monolithic_application.entity.User;
import com.example.ust.monolithic_application.service.UserService;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public User addUser(@RequestBody User user) {
        return userService.createUser(user);
    }

    @GetMapping
    public List<User> getUsers() {
        return userService.getAllUsers();
    }
}