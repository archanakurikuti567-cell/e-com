/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.e_com.controller;

import com.example.e_com.dto.RegisterRequest;
import com.example.e_com.dto.UserResponse;
import com.example.e_com.entity.User;
import com.example.e_com.repository.UserRepository;
import com.example.e_com.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 *
 * @author user
 */
@RestController
@RequestMapping("/api/users")
public class UserController {
        
    @Autowired
    private UserService userService;
            
    @PostMapping("/register")
    public UserResponse register(@RequestBody RegisterRequest request) {
        return userService.registerUser(request);
    }
}
