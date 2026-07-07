package com.attendance.dto;

import com.attendance.enums.SessionType;

public class QRGenerationRequest {

    private Integer batchNo;
    private SessionType sessionType;

    public Integer getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(Integer batchNo) {
        this.batchNo = batchNo;
    }

    public SessionType getSessionType() {
        return sessionType;
    }

    public void setSessionType(SessionType sessionType) {
        this.sessionType = sessionType;
    }
}