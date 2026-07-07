package com.attendance.service;

public interface QRService {

    byte[] generateQrImage(String token)
            throws Exception;
}