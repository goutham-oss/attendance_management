package com.attendance.dto;

public class TeacherReportResponse {

    private Integer batchNo;
    private Long totalStudents;
    private Long presentToday;
    private Long absentToday;
    private Double averageAttendance;

    public Integer getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(Integer batchNo) {
        this.batchNo = batchNo;
    }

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

    public Double getAverageAttendance() {
        return averageAttendance;
    }

    public void setAverageAttendance(
            Double averageAttendance) {

        this.averageAttendance =
                averageAttendance;
    }
}