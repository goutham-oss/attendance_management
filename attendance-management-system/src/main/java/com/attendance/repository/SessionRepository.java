package com.attendance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.attendance.entity.Session;

public interface SessionRepository
        extends JpaRepository<Session, Long> {

    Optional<Session> findByQrToken(String qrToken);

}