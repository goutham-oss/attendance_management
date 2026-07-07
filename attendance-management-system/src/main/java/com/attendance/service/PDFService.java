package com.attendance.service;

public interface PDFService {

    byte[] generateAttendancePdf(
            Integer batchNo)
            throws Exception;
}