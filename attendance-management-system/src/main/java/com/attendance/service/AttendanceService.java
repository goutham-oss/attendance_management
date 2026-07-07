package com.attendance.service;

import java.util.List;

import com.attendance.dto.AttendanceResponse;
import com.attendance.dto.QRScanRequest;
import com.attendance.dto.StudentAttendanceResponse;
import com.attendance.entity.QRSession;
import com.attendance.enums.SessionType;

public interface AttendanceService {

    String markAttendance(QRScanRequest request);

    QRSession createSession(
            Integer batchNo,
            SessionType sessionType);
    
    List<AttendanceResponse> getAttendanceBySession(
            Long sessionId);
    
    List<StudentAttendanceResponse> getStudentAttendance(String rollNo);
}