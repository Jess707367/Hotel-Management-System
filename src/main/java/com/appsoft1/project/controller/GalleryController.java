package com.appsoft1.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

@Controller
public class GalleryController {

    private static final String UPLOAD_DIR = "src/main/resources/static/uploads/";

    @GetMapping("/gallery")
    public String getGallery(Model model) {
        File folder = new File(UPLOAD_DIR);
        File[] files = folder.listFiles();
        List<String> images = new ArrayList<>();

        if (files != null) {
            for (File file : files) {
                images.add("/uploads/" + file.getName());
            }
        }

        model.addAttribute("imglist", images);
        return "GalleryForm";
    }
}
