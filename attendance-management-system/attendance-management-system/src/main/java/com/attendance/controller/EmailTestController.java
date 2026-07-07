package com.attendance.controller;

import org.springframework.web.bind.annotation.*;

import com.attendance.service.EmailService;

@RestController
@RequestMapping("/api/test")
public class EmailTestController {

    private final EmailService emailService;

    public EmailTestController(
            EmailService emailService) {

        this.emailService = emailService;
    }

    @GetMapping("/mail")
    public String testMail() {

        emailService.sendOTP(
                "gouthamvangari4420@gmail.com",
                "123456");

        return "Mail Sent";
    }
}