package com.attendance.scheduler;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.attendance.entity.QRSession;
import com.attendance.repository.QRSessionRepository;

@Component
public class QRExpiryScheduler {

    private final QRSessionRepository qrSessionRepository;

    public QRExpiryScheduler(
            QRSessionRepository qrSessionRepository) {

        this.qrSessionRepository = qrSessionRepository;
    }

    @Scheduled(fixedRate = 60000)
    public void expireQRCodes() {

        List<QRSession> expiredSessions =
                qrSessionRepository
                .findByActiveTrueAndExpiryTimeBefore(
                        LocalDateTime.now());

        for(QRSession session : expiredSessions) {

            session.setActive(false);

            qrSessionRepository.save(session);
        }

        if(!expiredSessions.isEmpty()) {

            System.out.println(
                    expiredSessions.size()
                    + " QR sessions expired.");
        }
    }
}