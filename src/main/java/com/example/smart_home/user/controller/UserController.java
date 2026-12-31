package com.example.smart_home.user.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.smart_home.user.dto.response.UserDetailResponse;
import com.example.smart_home.user.service.UserService;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@AllArgsConstructor
@RequestMapping("/api/v1/users")
public class UserController {
    private final UserService userService;
    @GetMapping("/current_user")
    public UserDetailResponse getCurrentInfo() {
        return userService.getCurrentUserInfo();
    }
    
}
