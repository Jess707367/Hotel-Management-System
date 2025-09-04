//package com.appsoft1.project.controller;
//
//import jakarta.servlet.http.HttpSession;
//import org.springframework.stereotype.Controller;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.RequestParam;
//import org.springframework.ui.Model;
//
//@Controller
//public class AdminController {
//
//    // Admin Login Form
//    @GetMapping("/admin/login")
//    public String showLoginForm() {
//        return "AdminLogin";  // src/main/resources/templates/AdminLogin.html
//    }
//
//    // Handle Admin Login Submission
//    @PostMapping("/admin/login")
//    public String processLogin(@RequestParam String username,
//                               @RequestParam String password,
//                               HttpSession session,
//                               Model model) {
//        if ("admin".equals(username) && "admin123".equals(password)) {
//            session.setAttribute("adminUser", username);
//            return "redirect:/admin/dashboard";  // Redirect to dashboard route
//        } else {
//            model.addAttribute("error", "Invalid username or password");
//            return "AdminLogin";
//        }
//    }
//
//    // Admin Dashboard View (protected)
//    @GetMapping("/admin/dashboard")
//    public String adminDashboard(HttpSession session) {
//        if (session.getAttribute("adminUser") == null) {
//            return "redirect:/admin/login";
//        }
//        return "admin-dashboard";  // src/main/resources/templates/admin-dashboard.html
//    }
//    @GetMapping("/admin/logout")
//    public String logout(HttpSession session) {
//        session.invalidate();   // clear the session
//        return "redirect:/";    // redirect to homepage
//    }
//
//
//}
package com.appsoft1.project.controller;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;

@Controller
public class AdminController {

    // Admin Login Form
    @GetMapping("/admin/login")
    public String showLoginForm() {
        return "AdminLogin";  // src/main/resources/templates/AdminLogin.html
    }

    // Handle Admin Login Submission
    @PostMapping("/admin/login")
    public String processLogin(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            HttpSession session,
            Model model) {

        // Hard-coded credentials
        if ("admin".equals(username) && "admin123".equals(password)) {
            session.setAttribute("adminUser", username);
            return "redirect:/admin/dashboard";  // Redirect to dashboard route
        } else {
            model.addAttribute("error", "Invalid username or password");
            return "AdminLogin";  // Return back to login page with error
        }
    }

    // Admin Dashboard View (protected)
    @GetMapping("/admin/dashboard")
    public String adminDashboard(HttpSession session) {
        if (session.getAttribute("adminUser") == null) {
            return "redirect:/admin/login";  // Redirect if not logged in
        }
        return "admin-dashboard";  // src/main/resources/templates/admin-dashboard.html
    }

    // Admin Logout
    @GetMapping("/admin/logout")
    public String logout(HttpSession session) {
        session.invalidate();   // Clear the session
        return "redirect:/";    // Redirect to homepage
    }
}
