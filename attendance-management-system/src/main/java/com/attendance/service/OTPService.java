package com.attendance.service;

public interface OTPService {

    void generateAndSendOTP(String email);

    boolean verifyOTP(
            String email,
            String otp);
    
    boolean verifyStudentOTP(
            String email,
            String otp);
}