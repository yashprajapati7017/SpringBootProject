package com.springsecurity.blogappapis.ServiceImple;

import com.springsecurity.blogappapis.Service.ImageUploadService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

@Service
public class ImageUploadImpl implements ImageUploadService {

    @Override
    public String UploadImage(String path, MultipartFile file)
            throws IOException {

        String fileName = file.getOriginalFilename();

        // Create directory
        File directory = new File(path);

        if (!directory.exists()) {
            directory.mkdirs();
        }

        // Create complete file path
        String filePath = path + File.separator + fileName;

        // Copy image
        Files.copy(
                file.getInputStream(),
                Paths.get(filePath),
                StandardCopyOption.REPLACE_EXISTING
        );

        return fileName;
    }

    @Override
    public InputStream gatchImage(String path, String fileName)
            throws FileNotFoundException {

        String filePath = path + File.separator + fileName;
        InputStream inputStream01 = new FileInputStream(filePath);
        return inputStream01;
    }
}
