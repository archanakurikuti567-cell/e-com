/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.e_com.service;

import com.example.e_com.dto.RegisterRequest;
import com.example.e_com.dto.UserResponse;

/**
 *
 * @author user
 */
public interface UserService {
    UserResponse registerUser(RegisterRequest request);    
}
