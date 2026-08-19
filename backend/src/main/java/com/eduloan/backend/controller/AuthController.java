package com.eduloan.backend.controller;

import com.eduloan.backend.dto.LoginRequestDTO;
import com.eduloan.backend.dto.LoginResponseDTO;
import com.eduloan.backend.dto.UserRegistrationDTO;
import com.eduloan.backend.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.eduloan.backend.dto.OTPVerificationDTO;
import com.eduloan.backend.dto.OTPVerificationResponseDTO;
import org.springframework.web.bind.annotation.CrossOrigin;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public String registerUser(
            @RequestBody UserRegistrationDTO request) {

        return userService.registerUser(request);
    }

    @PostMapping("/login")
    public LoginResponseDTO loginUser(
            @RequestBody LoginRequestDTO request) {

        return userService.loginUser(request);
    }
    @PostMapping("/verify-otp")
    public OTPVerificationResponseDTO verifyOtp(
            @RequestBody OTPVerificationDTO request) {

        return userService.verifyOtp(request);
    }
}