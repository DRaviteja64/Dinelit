package com.Self.StartUp.Service;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;

@Service
public class QrImageStorageService {

    private final String uploadDirectory = "uploads/qr";

    public String saveQrImage(Long tableId, byte[] imageBytes) {

        try {

            Path directory = Paths.get(uploadDirectory);

            Files.createDirectories(directory);

            String fileName = "table_" + tableId + ".png";

            Path filePath = directory.resolve(fileName);

            Files.write(filePath, imageBytes);

            return "/qr-images/" + fileName;

        } catch (Exception e) {

            throw new RuntimeException("Unable to save QR image", e);
        }
    }
}