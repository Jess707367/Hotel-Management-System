package com.appsoft1.project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class CustomerController {

    @GetMapping("/customer")
    public String customerPage() {
        return "customer";  // maps to customer.html in templates folder
    }
}
