package com.attendance.service;

public interface EmailService {

    void sendOTP(String email,
                 String otp);
    
    void sendAttendanceWarning(
            String email,
            String name,
            Double percentage);
}