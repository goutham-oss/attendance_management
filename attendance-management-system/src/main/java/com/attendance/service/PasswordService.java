package com.attendance.service;

public interface PasswordService {

    void sendResetOtp(String email);

    void resetPassword(
            String email,
            String newPassword);
    
     void verifyOtp(
            String email,
            String otp);
}