package com.appsoft1.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;

@Controller
public class UploadController {

    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    @GetMapping("/upload")
    public String showUploadForm() {
        return "UploadForm";
    }

    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("file") MultipartFile file, Model model) {
        if (file.isEmpty()) {
            model.addAttribute("error", "Please select a file to upload.");
            return "UploadForm";
        }

        // Check if file is an image (simple content type check)
        if (!file.getContentType().startsWith("image/")) {
            model.addAttribute("error", "Only image files are allowed.");
            return "UploadForm";
        }

        try {
            Path uploadPath = Paths.get(UPLOAD_DIR);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            Path filePath = uploadPath.resolve(file.getOriginalFilename());
            Files.copy(file.getInputStream(), filePath, StandardCopyOption.REPLACE_EXISTING);

            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
        } catch (IOException e) {
            e.printStackTrace();
            model.addAttribute("error", "Failed to upload file: " + e.getMessage());
        }

        return "UploadForm";
    }
}
