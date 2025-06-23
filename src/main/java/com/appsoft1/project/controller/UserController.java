package com.appsoft1.project.controller;

import com.appsoft1.project.model.User;
import com.appsoft1.projects.service.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    // 1. Default URL redirects to login selection
    @GetMapping("/")
    public String showInitialPage() {
        return "redirect:/login-selection";
    }

    // 2. Login Selection (Choose Admin or Customer)
    @GetMapping("/login-selection")
    public String chooseLogin() {
        return "LoginSelection";  // templates/LoginSelection.html
    }

    // 3. Fallback if someone directly opens /login
    @GetMapping("/login")
    public String redirectToLoginSelection() {
        return "redirect:/login-selection";
    }

    // 4. Admin Login Page (GET)
    @GetMapping("/login/admin")
    public String showAdminLogin(Model model) {
        model.addAttribute("user", new User());
        return "AdminLogin";  // templates/AdminLogin.html
    }

    // 5. Customer Login Page (GET)
    @GetMapping("/login/customer")
    public String showCustomerLogin(Model model) {
        model.addAttribute("user", new User());
        return "Login";  // templates/Login.html (customer login form)
    }

    // 6. Admin Login Submit (POST)
    @PostMapping("/login/admin")
    public String doAdminLogin(@ModelAttribute User user, Model model) {
        User admin = userService.login(user.getUsername(), user.getPassword());
        if (admin != null && admin.isAdmin()) {
            return "AdminNavbar";  // Admin dashboard page
        }
        model.addAttribute("error", "Invalid admin credentials");
        return "AdminLogin";
    }

    // 7. Customer Login Submit (POST) — redirects on success to /homepage
    @PostMapping("/login/customer")
    public String doCustomerLogin(@ModelAttribute User user, Model model) {
        User customer = userService.login(user.getUsername(), user.getPassword());
        if (customer != null && !customer.isAdmin()) {
            // Save user info in session or model as needed (optional)
            return "redirect:/homepage";  // Redirect so URL changes
        }
        model.addAttribute("error", "Invalid username or password");
        return "Login";  // back to login form with error
    }

    // 8. Signup Form (GET)
    @GetMapping("/signup")
    public String showSignupForm(Model model) {
        model.addAttribute("user", new User());
        return "Signup";  // templates/Signup.html
    }

    // 9. Signup Submit (POST)
    @PostMapping("/signup")
    public String processSignup(@ModelAttribute User user, Model model) {
        userService.signup(user);
        model.addAttribute("message", "Signup successful. Please log in.");
        return "Login";
    }

    // 10. Logout
    @GetMapping("/logout")
    public String logout() {
        // TODO: invalidate session if using HttpSession
        return "redirect:/login-selection";
    }

    // 11. Homepage (GET)
    @GetMapping("/homepage")
    public String home(Model model) {
        // You can add user data here to the model if needed for display
        return "HomePage";  // templates/HomePage.html
    }
}
