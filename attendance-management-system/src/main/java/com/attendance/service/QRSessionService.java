package com.attendance.service;

import com.attendance.dto.QRGenerationRequest;
import com.attendance.entity.QRSession;

public interface QRSessionService {

    QRSession generateQR(QRGenerationRequest request);
}