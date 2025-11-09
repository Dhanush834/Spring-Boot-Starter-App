package com.example.demo.controller;

import com.example.demo.Services.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<Map<String, Object>> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{username}")
    public Map<String, Object> getUser(@PathVariable String username) {
        return userService.getUserByUsername(username);
    }


    @PostMapping
    public Map<String, Object> addUser(@RequestBody Map<String, Object> user) {
        return userService.registerUser(user);
    }
}
