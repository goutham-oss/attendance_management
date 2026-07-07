package com.attendance.service;

public interface ExcelService {

    byte[] generateAttendanceReport(
            Integer batchNo)
            throws Exception;
}