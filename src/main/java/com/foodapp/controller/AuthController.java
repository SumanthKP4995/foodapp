package com.foodapp.controller;

import com.foodapp.entity.User;
import com.foodapp.security.JwtUtil;
import com.foodapp.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userService.register(user);
    }
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody User user) {

        User existingUser = userService.login(user.getUsername(), user.getPassword());

        return jwtUtil.generateToken(existingUser.getUsername());
    }
}