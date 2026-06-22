package uz.ecommerce.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import uz.ecommerce.exception.ApiResponse;
import uz.ecommerce.service.FileUploadService;

@RestController
@RequiredArgsConstructor
public class FileUploadController {

    private final FileUploadService fileUploadService;

    // Rasm yuklash — faqat ADMIN
    @PostMapping("/api/admin/upload")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<String>> upload(
            @RequestParam("file") MultipartFile file) {
        String url = fileUploadService.upload(file);
        return ResponseEntity.ok(ApiResponse.success("Rasm yuklandi", url));
    }

    // Rasmni o'chirish — faqat ADMIN
    @DeleteMapping("/api/admin/upload")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ApiResponse<Void>> delete(
            @RequestParam("url") String url) {
        fileUploadService.delete(url);
        return ResponseEntity.ok(ApiResponse.success("Rasm o'chirildi", null));
    }
}
