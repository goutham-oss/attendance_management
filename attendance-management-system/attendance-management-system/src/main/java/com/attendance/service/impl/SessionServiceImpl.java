package com.attendance.service.impl;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.attendance.dto.CreateSessionRequest;
import com.attendance.dto.SessionResponse;
import com.attendance.entity.Session;
import com.attendance.repository.SessionRepository;
import com.attendance.service.SessionService;
import java.util.List;

@Service
public class SessionServiceImpl
        implements SessionService {

    private final SessionRepository sessionRepository;

    public SessionServiceImpl(
            SessionRepository sessionRepository) {

        this.sessionRepository =
                sessionRepository;
    }

    @Override
    public SessionResponse createSession(
            CreateSessionRequest request) {

        String token =
                UUID.randomUUID()
                        .toString();

        Session session =
                new Session();

        session.setSessionName(
                request.getSessionName());

        session.setBatchNo(
                request.getBatchNo());

        session.setSessionType(
                request.getSessionType());

        session.setQrToken(token);

        session.setCreatedTime(
                LocalDateTime.now());

        session.setActive(true);

        Session saved =
                sessionRepository.save(
                        session);

        SessionResponse response =
                new SessionResponse();

        response.setSessionId(
                saved.getSessionId());

        response.setSessionName(
                saved.getSessionName());

        response.setBatchNo(
                saved.getBatchNo());

        response.setSessionType(
                saved.getSessionType());

        response.setQrToken(
                saved.getQrToken());

        return response;
    }
    
    @Override
    public List<Session> getAllSessions() {

        List<Session> sessions =
                sessionRepository.findAll();

        for (Session session : sessions) {

            if (session.getActive()
                    &&
                    LocalDateTime.now().isAfter(
                            session.getCreatedTime()
                                    .plusMinutes(5))) {

                session.setActive(false);

                sessionRepository.save(session);
            }
        }

        return sessions;
    }

    
    
    @Override
    public SessionResponse getSessionById(
            Long id) {

        Session session =
                sessionRepository
                .findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Session not found"));

        SessionResponse response =
                new SessionResponse();

        response.setSessionId(
                session.getSessionId());

        response.setSessionName(
                session.getSessionName());

        response.setBatchNo(
                session.getBatchNo());

        response.setSessionType(
                session.getSessionType());

        response.setQrToken(
                session.getQrToken());

        response.setCreatedTime(
                session.getCreatedTime());

        response.setActive(
                session.getActive());

        return response;
    }
}