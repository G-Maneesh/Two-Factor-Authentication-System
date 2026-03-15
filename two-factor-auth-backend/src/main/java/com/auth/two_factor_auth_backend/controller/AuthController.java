package com.auth.two_factor_auth_backend.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.auth.two_factor_auth_backend.model.User;
import com.auth.two_factor_auth_backend.service.OtpService;
import com.auth.two_factor_auth_backend.service.UserService;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/api")
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private OtpService otpService;

    @PostMapping("/login")
    public String loginUser(@RequestBody User user){

        User existingUser = userService.findByUsername(user.getUsername());

        if (existingUser == null) {
            return "User not found";
        }

        if (!existingUser.getPassword().equals(user.getPassword())) {
            return "Invalid password";
        }

        otpService.generateOtp(
                existingUser.getUsername(),
                existingUser.getEmail()
        );

        return "OTP sent to your email";
    }

    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String username, @RequestParam String otp) {

        boolean isValid = otpService.verifyOtp(username, otp);

        if (isValid) {
            return "Login successful";
        }

        return "Invalid OTP";
    }
}