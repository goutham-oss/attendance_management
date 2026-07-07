package com.attendance.service.impl;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.attendance.entity.EmailOTP;
import com.attendance.repository.EmailOTPRepository;
import com.attendance.service.EmailService;
import com.attendance.service.OTPService;
import com.attendance.entity.Student;
import com.attendance.repository.StudentRepository;

@Service
public class OTPServiceImpl
        implements OTPService {

    private final EmailOTPRepository otpRepository;
    private final EmailService emailService;
    private final StudentRepository studentRepository;

    public OTPServiceImpl(
            EmailOTPRepository otpRepository,
            EmailService emailService,
            StudentRepository studentRepository) {

        this.otpRepository = otpRepository;
        this.emailService = emailService;
        this.studentRepository = studentRepository;
    }

    @Override
    public void generateAndSendOTP(
            String email) {

        String otp =
                String.valueOf(
                        100000
                        + new Random()
                        .nextInt(900000));

        EmailOTP emailOTP =
                new EmailOTP();

        emailOTP.setEmail(email);
        emailOTP.setOtp(otp);

        emailOTP.setExpiryTime(
                LocalDateTime.now()
                .plusMinutes(5));

        otpRepository.save(emailOTP);

        emailService.sendOTP(
                email,
                otp);
    }

    @Override
    public boolean verifyOTP(
            String email,
            String otp) {

        EmailOTP savedOTP =
                otpRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "OTP not found"));

        if(LocalDateTime.now()
                .isAfter(
                        savedOTP.getExpiryTime())) {

            return false;
        }

        return savedOTP.getOtp()
                .equals(otp);
    }

    @Override
    public boolean verifyStudentOTP(
            String email,
            String otp) {

        System.out.println("VERIFYING OTP FOR: " + email);

        EmailOTP savedOTP =
                otpRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "OTP not found"));

        if(LocalDateTime.now()
                .isAfter(savedOTP.getExpiryTime())) {

            System.out.println("OTP EXPIRED");
            return false;
        }

        if(!savedOTP.getOtp().equals(otp)) {

            System.out.println("OTP DOES NOT MATCH");
            return false;
        }

        Student student =
                studentRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student not found"));

        System.out.println("FOUND STUDENT: " + student.getRollNo());

        student.setVerified(true);

        Student updatedStudent =
                studentRepository.save(student);

        System.out.println("UPDATED VERIFIED = "
                + updatedStudent.getVerified());

        otpRepository.delete(savedOTP);

        return true;
    }
}