package uz.ecommerce.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
public class FileUploadService {
    @Value("${app.upload-dir}")
    private String uploadDir;

    // Rasm yuklash

    public String upload(MultipartFile file) {
        // 1. Fayl turini tekshirish
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new RuntimeException("Faqat rasm fayllar qabul qilinadi");
        }

        // 2. Fayl hajmi tekshirish (10MB)
        if (file.getSize() > 10 * 1024 * 1024) {
            throw new RuntimeException("Fayl hajmi 10MB dan oshmasin");
        }

        try {
            // 3. Papka yaratish (yo'q bo'lsa)
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // 4. Unikal fayl nomi yaratish
            String extension = getExtentions(file.getOriginalFilename());
            String fileName = UUID.randomUUID() + "." + extension;

            // 5. Faylni saqlash
            Path filePath = uploadPath.resolve(fileName);
            Files.copy(file.getInputStream(), filePath,
                    StandardCopyOption.REPLACE_EXISTING);

            // 6. URL qaytarish
            return "http://localhost:8080/uploads/" + fileName;
        } catch (IOException e) {
            throw new RuntimeException("Faylni saqlashda xato: " + e.getMessage());
        }
    }

    public void delete(String fileUrl) {
        try {
            String fileName = fileUrl.replace("/uploads/", "");
            Path filePath = Paths.get(uploadDir).resolve(fileName);
            Files.deleteIfExists(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Faylni o'chirishda xato: " + e.getMessage());
        }
    }

    private String getExtentions(String fileName) {
        if (fileName == null || !fileName.contains(".")) return "jpg";
        return fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    }
}
