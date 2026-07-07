package com.attendance.service;

import java.util.List;

import com.attendance.dto.CreateSessionRequest;
import com.attendance.dto.SessionResponse;
import com.attendance.entity.Session;

public interface SessionService {

    SessionResponse createSession(
            CreateSessionRequest request);

    List<Session> getAllSessions();

    SessionResponse getSessionById(
            Long id);
}