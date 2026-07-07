package com.attendance.dto;

import java.time.LocalDateTime;

import com.attendance.enums.SessionType;

public class SessionResponse {

    private Long sessionId;
    private String sessionName;
    private Integer batchNo;
    private SessionType sessionType;
    private String qrToken;

    public Long getSessionId() {
        return sessionId;
    }

    public void setSessionId(Long sessionId) {
        this.sessionId = sessionId;
    }

    public String getSessionName() {
        return sessionName;
    }

    public void setSessionName(String sessionName) {
        this.sessionName = sessionName;
    }

    public Integer getBatchNo() {
        return batchNo;
    }

    public void setBatchNo(Integer batchNo) {
        this.batchNo = batchNo;
    }

    public SessionType getSessionType() {
        return sessionType;
    }

    public void setSessionType(SessionType sessionType2) {
        this.sessionType = sessionType2;
    }

    public String getQrToken() {
        return qrToken;
    }

    public void setQrToken(String qrToken) {
        this.qrToken = qrToken;
    }

	public void setCreatedTime(LocalDateTime createdTime) {
		// TODO Auto-generated method stub
		
	}

	public void setActive(Boolean active) {
		// TODO Auto-generated method stub
		
	}
}