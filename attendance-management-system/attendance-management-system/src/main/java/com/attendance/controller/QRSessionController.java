package com.attendance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.attendance.dto.QRGenerationRequest;
import com.attendance.entity.QRSession;
import com.attendance.service.QRSessionService;

@RestController
@RequestMapping("/api/qr")
public class QRSessionController {

    private final QRSessionService qrSessionService;

    public QRSessionController(QRSessionService qrSessionService) {
        this.qrSessionService = qrSessionService;
    }

    @PostMapping("/generate")
    public ResponseEntity<QRSession> generateQR(
            @RequestBody QRGenerationRequest request) {

        return ResponseEntity.ok(
                qrSessionService.generateQR(request));
    }
}