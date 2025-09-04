package com.qrcode.app;

import com.github.sarxos.webcam.Webcam;
import com.google.zxing.*;
import com.google.zxing.client.j2se.BufferedImageLuminanceSource;
import com.google.zxing.common.HybridBinarizer;

import java.awt.Dimension;
import java.awt.image.BufferedImage;

public class WebcamQRCodeScanner {

    public static void main(String[] args) {
        // Open default webcam
        Webcam webcam = Webcam.getDefault();
        if (webcam == null) {
            System.out.println("No webcam detected.");
            return;
        }

        // Set desired resolution
        webcam.setViewSize(new Dimension(640, 480));
        webcam.open();

        System.out.println("Scanning for QR Code... Show a QR Code to your webcam.");

        Result result = null;

        // Keep scanning until a QR code is found
        while (true) {
            BufferedImage image = webcam.getImage();
            if (image == null) continue;

            LuminanceSource source = new BufferedImageLuminanceSource(image);
            BinaryBitmap bitmap = new BinaryBitmap(new HybridBinarizer(source));

            try {
                result = new MultiFormatReader().decode(bitmap);
            } catch (NotFoundException e) {
                // No QR code in this frame
            }

            if (result != null) {
                System.out.println("QR Code Detected:");
                System.out.println(result.getText());
                break;
            }

            try {
                Thread.sleep(100); // Slight delay to prevent overloading CPU
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        webcam.close();
        System.out.println("Scanner closed.");
    }
}
