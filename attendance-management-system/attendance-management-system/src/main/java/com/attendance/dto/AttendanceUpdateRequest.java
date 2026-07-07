package com.attendance.dto;

import java.time.LocalDate;

import com.attendance.enums.AttendanceStatus;
import com.attendance.enums.SessionType;

public class AttendanceUpdateRequest {

    private String rollNo;
    private LocalDate attendanceDate;
    private SessionType sessionType;
    private AttendanceStatus status;

    public String getRollNo() {
        return rollNo;
    }

    public void setRollNo(String rollNo) {
        this.rollNo = rollNo;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }

    public SessionType getSessionType() {
        return sessionType;
    }

    public void setSessionType(SessionType sessionType) {
        this.sessionType = sessionType;
    }

    public AttendanceStatus getStatus() {
        return status;
    }

    public void setStatus(AttendanceStatus status) {
        this.status = status;
    }
}