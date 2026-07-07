package com.attendance.dto;

public class TeacherDashboardResponse {

    private Long totalStudents;
    private Long presentToday;
    private Long absentToday;
    private Long defaulters;
    private Double averageAttendance;

    public Long getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Long totalStudents) {
        this.totalStudents = totalStudents;
    }

    public Long getPresentToday() {
        return presentToday;
    }

    public void setPresentToday(Long presentToday) {
        this.presentToday = presentToday;
    }

    public Long getAbsentToday() {
        return absentToday;
    }

    public void setAbsentToday(Long absentToday) {
        this.absentToday = absentToday;
    }

    public Long getDefaulters() {
        return defaulters;
    }

    public void setDefaulters(Long defaulters) {
        this.defaulters = defaulters;
    }

    public Double getAverageAttendance() {
        return averageAttendance;
    }

    public void setAverageAttendance(Double averageAttendance) {
        this.averageAttendance = averageAttendance;
    }
} 