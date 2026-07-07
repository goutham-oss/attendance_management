package com.attendance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.entity.QRSession;
import java.time.LocalDateTime;
import java.util.List;

public interface QRSessionRepository
        extends JpaRepository<QRSession, Long> {

    Optional<QRSession> findByToken(String token);
    
    List<QRSession> findByActiveTrueAndExpiryTimeBefore(
            LocalDateTime currentTime);
}