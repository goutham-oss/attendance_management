package com.attendance.service.impl;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.attendance.service.EmailService;

@Service
public class EmailServiceImpl
        implements EmailService {

    private final JavaMailSender mailSender;

    public EmailServiceImpl(
            JavaMailSender mailSender) {

        this.mailSender = mailSender;
    }

    @Override
    public void sendOTP(String email, String otp) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setFrom("attend.tracker974@gmail.com");
        message.setTo(email);

        message.setSubject("Attendance Tracker OTP");

        message.setText(
                "Your OTP is: "
                + otp
                + "\nValid for 5 minutes.");

        mailSender.send(message);
    }
    
    @Override
    public void sendAttendanceWarning(
            String email,
            String name,
            Double percentage) {

        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(email);

        message.setSubject(
                "Attendance Warning");

        message.setText(
                "Dear " + name + ",\n\n" +
                "Your attendance percentage is "
                + percentage + "%.\n\n" +
                "Minimum required attendance is 75%.\n\n" +
                "Please attend classes regularly.\n\n" +
                "Regards,\nAttendance Management System");

        mailSender.send(message);
    }
}