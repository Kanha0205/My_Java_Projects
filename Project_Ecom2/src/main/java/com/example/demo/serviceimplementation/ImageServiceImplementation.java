package com.example.demo.serviceimplementation;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.service.ImageService;

@Service
public class ImageServiceImplementation implements ImageService {

    @Override
    public String uploadImage(String path, MultipartFile file) {

        // 1. Get original filename
        String fileName = file.getOriginalFilename();

       
        try {
            // 3. Create folder if not exists (handles nested folders)
            File dir = new File(path);
            if (!dir.exists()) {
                dir.mkdirs();  // better than mkdir()
            }

            // 4. Full file path
            Path filePath = Paths.get(path, fileName);
           String filepath = path + File.separator+fileName;
            // 5. Copy file (replace if exists)
            Files.copy(file.getInputStream(), filePath);

        } catch (IOException e) {
            throw new RuntimeException("Image upload failed", e);
        }

        return fileName;
    }
}