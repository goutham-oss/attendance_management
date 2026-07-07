package com.attendance.service.impl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.attendance.dto.QRGenerationRequest;
import com.attendance.entity.QRSession;
import com.attendance.repository.QRSessionRepository;
import com.attendance.service.QRSessionService;

@Service
public class QRSessionServiceImpl implements QRSessionService {

    private final QRSessionRepository qrSessionRepository;

    public QRSessionServiceImpl(QRSessionRepository qrSessionRepository) {
        this.qrSessionRepository = qrSessionRepository;
    }

    @Override
    public QRSession generateQR(QRGenerationRequest request) {

        String token = UUID.randomUUID().toString();

        QRSession session = new QRSession();

        session.setBatchNo(request.getBatchNo());
        session.setSessionType(request.getSessionType());
        session.setToken(token);
        session.setAttendanceDate(LocalDate.now());
        session.setCreatedTime(LocalDateTime.now());
        session.setExpiryTime(LocalDateTime.now().plusMinutes(15));
        session.setActive(true);

        return qrSessionRepository.save(session);
    }
}