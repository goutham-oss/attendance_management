package com.attendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.entity.EmailOTP;
import java.util.Optional;

public interface EmailOTPRepository
        extends JpaRepository<EmailOTP, String> {
	Optional<EmailOTP> findByEmail(String email);
}