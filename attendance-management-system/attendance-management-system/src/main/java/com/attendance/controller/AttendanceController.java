package com.attendance.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.attendance.dto.AttendanceResponse;
import com.attendance.dto.CreateSessionRequest;
import com.attendance.dto.QRScanRequest;
import com.attendance.dto.StudentAttendanceResponse;
import com.attendance.entity.QRSession;
import com.attendance.service.AttendanceService;
import com.attendance.service.QRService;

import java.util.List;

import org.springframework.http.MediaType;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final QRService qrService;

    public AttendanceController(
            AttendanceService attendanceService,
            QRService qrService) {

        this.attendanceService = attendanceService;
        this.qrService = qrService;
    }

    @PostMapping("/scan")
    public ResponseEntity<String> scanQR(
            @RequestBody QRScanRequest request) {

        try {

            String result =
                    attendanceService
                            .markAttendance(request);

            return ResponseEntity.ok(result);

        } catch (RuntimeException e) {

            String message = e.getMessage();

            if ("Attendance already marked".equals(message)) {
                return ResponseEntity
                        .status(409)
                        .body(message);
            }

            if ("QR Expired".equals(message)) {
                return ResponseEntity
                        .status(410)
                        .body(message);
            }

            if ("Invalid QR".equals(message)) {
                return ResponseEntity
                        .status(404)
                        .body(message);
            }

            return ResponseEntity
                    .badRequest()
                    .body(message);
        }
    }
    
    @GetMapping("/qr-image/{token}")
    public ResponseEntity<byte[]> getQrImage(
            @PathVariable String token)
            throws Exception {

        byte[] qrImage =
                qrService.generateQrImage(
                        token);

        return ResponseEntity.ok()
                .contentType(
                        MediaType.IMAGE_PNG)
                .body(qrImage);
    }
    
    @PostMapping("/create-session")
    public ResponseEntity<QRSession>
    createSession(
            @RequestBody
            CreateSessionRequest request) {

        return ResponseEntity.ok(
                attendanceService
                        .createSession(
                                request.getBatchNo(),
                                request.getSessionType()));
    }
    
    @GetMapping("/session/{sessionId}")
    public List<AttendanceResponse>
    getAttendanceBySession(
            @PathVariable Long sessionId) {

        return attendanceService
                .getAttendanceBySession(sessionId);
    }
    
    
    @GetMapping("/student/{rollNo}")
    public List<StudentAttendanceResponse>
    getStudentAttendance(
            @PathVariable String rollNo) {

        return attendanceService
                .getStudentAttendance(rollNo);
    }
}