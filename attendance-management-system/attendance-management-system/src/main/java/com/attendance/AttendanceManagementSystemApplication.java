package com.attendance;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@SpringBootApplication
@EnableScheduling

public class AttendanceManagementSystemApplication {

	public static void main(String[] args) {

	    BCryptPasswordEncoder encoder =
	            new BCryptPasswordEncoder();

	    System.out.println(
	            "BCrypt = " +
	            encoder.encode("admin123"));

	    SpringApplication.run(
	            AttendanceManagementSystemApplication.class,
	            args);
	}
}
