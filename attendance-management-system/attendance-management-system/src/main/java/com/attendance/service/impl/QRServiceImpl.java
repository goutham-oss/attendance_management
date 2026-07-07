package com.attendance.service.impl;

import java.io.ByteArrayOutputStream;

import org.springframework.stereotype.Service;

import com.attendance.service.QRService;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.common.BitMatrix;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

@Service
public class QRServiceImpl implements QRService {

    @Override
    public byte[] generateQrImage(
            String token)
            throws Exception {

        QRCodeWriter qrCodeWriter =
                new QRCodeWriter();

        BitMatrix bitMatrix =
                qrCodeWriter.encode(
                        token,
                        BarcodeFormat.QR_CODE,
                        300,
                        300);

        BufferedImage image =
                new BufferedImage(
                        300,
                        300,
                        BufferedImage.TYPE_INT_RGB);

        for (int x = 0; x < 300; x++) {

            for (int y = 0; y < 300; y++) {

                image.setRGB(
                        x,
                        y,
                        bitMatrix.get(x, y)
                                ? 0x000000
                                : 0xFFFFFF);
            }
        }

        ByteArrayOutputStream baos =
                new ByteArrayOutputStream();

        ImageIO.write(
                image,
                "PNG",
                baos);

        return baos.toByteArray();
    }
}