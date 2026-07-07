package com.attendance.dto;

import java.time.LocalDate;

public class AttendanceHistoryResponse {

    private LocalDate attendanceDate;

    private String sessionType;

    private String status;

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(
            LocalDate attendanceDate) {

        this.attendanceDate =
                attendanceDate;
    }

    public String getSessionType() {
        return sessionType;
    }

    public void setSessionType(
            String sessionType) {

        this.sessionType =
                sessionType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }
}