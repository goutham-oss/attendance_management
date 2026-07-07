package com.attendance.service.impl;

import java.util.Random;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.attendance.entity.EmailOTP;
import com.attendance.entity.Student;
import com.attendance.repository.EmailOTPRepository;
import com.attendance.repository.StudentRepository;
import com.attendance.service.EmailService;
import com.attendance.service.PasswordService;

@Service
public class PasswordServiceImpl implements PasswordService {

    private final StudentRepository studentRepository;
    private final EmailOTPRepository otpRepository;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public PasswordServiceImpl(
            StudentRepository studentRepository,
            EmailOTPRepository otpRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder) {

        this.studentRepository = studentRepository;
        this.otpRepository = otpRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void sendResetOtp(String email) {

        studentRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Email not found"));

        String otp =
                String.valueOf(
                        100000 +
                        new Random().nextInt(900000));

        EmailOTP emailOtp =
                new EmailOTP();

        emailOtp.setEmail(email);
        emailOtp.setOtp(otp);
        
        emailOtp.setVerified(false);
        
        emailOtp.setExpiryTime(
                java.time.LocalDateTime.now()
                .plusMinutes(10));

        otpRepository.save(emailOtp);

        emailService.sendOTP(
                email,
                otp);
    }

    @Override
    public void resetPassword(
            String email,
            String newPassword) {
    	
    	EmailOTP otpRecord =
    	        otpRepository.findByEmail(email)
    	        .orElseThrow(() ->
    	                new RuntimeException(
    	                        "OTP not found"));

    	if (!otpRecord.isVerified()) {

    	    throw new RuntimeException(
    	            "Verify OTP first");
    	}

        Student student =
                studentRepository
                        .findByEmail(email)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Student not found"));

        student.setPassword(
                passwordEncoder.encode(
                        newPassword));

        studentRepository.save(student);
        
        otpRepository.delete(otpRecord);
    }
    
    @Override
    public void verifyOtp(
            String email,
            String otp) {

        EmailOTP otpRecord =
                otpRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "OTP not found"));

        if (!otpRecord.getOtp().equals(otp)) {

            throw new RuntimeException(
                    "Invalid OTP");
        }

        otpRecord.setVerified(true);

        otpRepository.save(otpRecord);
    }
}