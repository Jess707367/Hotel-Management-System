package com.appsoft1.project.controller;

import com.appsoft1.project.model.Payment;
import com.appsoft1.projects.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Show payment form with bookingId
    @GetMapping("/payment/{bookingId}")
    public String showPaymentForm(@PathVariable Long bookingId, Model model) {
        Payment payment = new Payment();
        payment.setBookingId(bookingId);
        model.addAttribute("payment", payment);
        return "payment_form";  // templates/payment_form.html
    }

    // Save payment and redirect to success page
    @PostMapping("/payment/save")
    public String savePayment(@ModelAttribute Payment payment) {
        paymentService.savePayment(payment);
        return "redirect:/payment/success";
    }

    // Payment success page
    @GetMapping("/payment/success")
    public String paymentSuccess() {
        return "payment_success";  // templates/payment_success.html
    }

    // List all payments with URL /payment_list
    @GetMapping("/payment_list")
    public String paymentList(Model model) {
        model.addAttribute("payments", paymentService.getAllPayments());
        return "payment_list";  // This should be the exact name of your HTML file without .html
    }

    // Show edit payment form
    @GetMapping("/payment/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Payment payment = paymentService.getPaymentById(id);
        model.addAttribute("payment", payment);
        return "edit_payment"; // templates/edit_payment.html
    }

    // Handle form submission and update payment, then redirect to /payment_list
    @PostMapping("/payment/update")
    public String updatePayment(@ModelAttribute Payment payment) {
        paymentService.savePayment(payment);
        return "redirect:/payment_list";
    }

    // Delete payment by id, then redirect to /payment_list
    @GetMapping("/payment/delete/{id}")
    public String deletePayment(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return "redirect:/payment_list";
    }
}
