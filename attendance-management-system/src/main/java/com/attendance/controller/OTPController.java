package com.attendance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.attendance.dto.OTPVerificationRequest;
import com.attendance.service.OTPService;

@RestController
@RequestMapping("/api/otp")
public class OTPController {

    private final OTPService otpService;

    public OTPController(
            OTPService otpService) {

        this.otpService = otpService;
    }

    @PostMapping("/send/{email}")
    public ResponseEntity<String>
    sendOTP(
            @PathVariable String email) {

        otpService.generateAndSendOTP(
                email);

        return ResponseEntity.ok(
                "OTP sent successfully");
    }

    @PostMapping("/verify")
    public ResponseEntity<String>
    verifyOTP(
            @RequestBody
            OTPVerificationRequest request) {

    	boolean verified =
    	        otpService.verifyStudentOTP(
    	                request.getEmail(),
    	                request.getOtp());

        if(verified) {
            return ResponseEntity.ok(
                    "OTP verified");
        }

        return ResponseEntity.badRequest()
                .body("Invalid or Expired OTP");
    }
}