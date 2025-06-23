package com.appsoft1.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.appsoft1.project.model.Booking;
import com.appsoft1.project.model.Contact;


@Controller
public class ContactController {

   
        // 1️⃣ Redirect /contact → static/contact.html
        @GetMapping("/contact")
        public String showContactForm() {
            return "redirect:/contact.html";
        }

        // 2️⃣ Handle submission
        @PostMapping("/contact")
        public String handleContactForm(@ModelAttribute Contact contact) {
            System.out.println("Name:    " + contact.getName());
            System.out.println("Email:   " + contact.getEmail());
            System.out.println("Phone:   " + contact.getPhone());
            System.out.println("Message: " + contact.getMessage());
            return "redirect:/contactconfirm";
        }

        // 3️⃣ Serve confirmation as a Thymeleaf template
        @GetMapping("/contactconfirm")
        public String showContactConfirm(Model model) {
            model.addAttribute("booking", new Booking()); // or fetch existing booking object
            return "contactconfirm";
        }

    }
