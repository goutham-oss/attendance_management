package com.attendance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.attendance.dto.ForgotPasswordRequest;
import com.attendance.dto.ResetPasswordRequest;
import com.attendance.dto.VerifyOtpRequest;
import com.attendance.service.PasswordService;

@RestController
@RequestMapping("/api/password")
public class PasswordController {

    @Autowired
    private PasswordService passwordService;

    @PostMapping("/forgot")
    public ResponseEntity<String>
    forgotPassword(
            @RequestBody
            ForgotPasswordRequest request) {

        passwordService.sendResetOtp(
                request.getEmail());

        return ResponseEntity.ok(
                "OTP sent successfully");
    }

    @PostMapping("/reset")
    public ResponseEntity<String>
    resetPassword(
            @RequestBody
            ResetPasswordRequest request) {

        passwordService.resetPassword(
                request.getEmail(),
                request.getNewPassword());

        return ResponseEntity.ok(
                "Password updated successfully");
    }
    
    @PostMapping("/verify-otp")
    public ResponseEntity<String> verifyOtp(
            @RequestBody
            VerifyOtpRequest request) {

        passwordService.verifyOtp(
                request.getEmail(),
                request.getOtp());

        return ResponseEntity.ok(
                "OTP Verified Successfully");
}
}