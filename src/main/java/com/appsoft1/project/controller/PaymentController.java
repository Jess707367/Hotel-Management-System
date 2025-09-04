package com.appsoft1.project.controller;

import com.appsoft1.project.model.Payment;
import com.appsoft1.projects.service.PaymentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
//
//@Controller
//@RequestMapping("/payment") // Prefix all mappings with /payment
//public class PaymentController {
//
//    @Autowired
//    private PaymentService paymentService;
//
//    // Show payment form for a specific booking
//    @GetMapping("/{bookingId}")
//    public String showPaymentForm(@PathVariable Long bookingId, Model model) {
//        Payment payment = new Payment();
//        payment.setBookingId(bookingId);
//        model.addAttribute("payment", payment);
//        return "payment_form";  // templates/payment_form.html
//    }
//
//    // Save a new payment
//    @PostMapping("/save")
//    public String savePayment(@ModelAttribute Payment payment) {
//        paymentService.savePayment(payment);
//        return "redirect:/payment/success";
//    }
//
//    // Payment success page
//    @GetMapping("/success")
//    public String paymentSuccess() {
//        return "payment_success";  // templates/payment_success.html
//    }
//
//    // List all payments
//    @GetMapping("/list")
//    public String paymentList(Model model) {
//        model.addAttribute("payments", paymentService.getAllPayments());
//        return "payment_list";  // templates/payment_list.html
//    }
//
//    // Show edit payment form
//    @GetMapping("/edit/{id}")
//    public String showEditForm(@PathVariable Long id, Model model) {
//        Payment payment = paymentService.getPaymentById(id);
//        if (payment == null) {
//            return "redirect:/payment/list"; // Avoid null pointer
//        }
//        model.addAttribute("payment", payment);
//        return "edit_payment";  // templates/edit_payment.html
//    }
//
//    // Update payment
//    @PostMapping("/update")
//    public String updatePayment(@ModelAttribute Payment payment) {
//        paymentService.savePayment(payment); // Reuse save for update
//        return "redirect:/payment/list";
//    }
//
//    // Delete payment
//    @GetMapping("/delete/{id}")
//    public String deletePayment(@PathVariable Long id) {
//        paymentService.deletePayment(id);
//        return "redirect:/payment/list";
//    }
//}


@Controller
@RequestMapping("/payment") // Prefix all routes with /payment
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // Show payment form for a specific booking
    @GetMapping("/{bookingId}")
    public String showPaymentForm(@PathVariable("bookingId") Long bookingId, Model model) {
        Payment payment = new Payment();
        payment.setBookingId(bookingId);
        model.addAttribute("payment", payment);
        return "payment_form";  // templates/payment_form.html
    }

    // Save a new payment
    @PostMapping("/save")
    public String savePayment(@ModelAttribute Payment payment) {
        paymentService.savePayment(payment);
        return "redirect:/payment/success";
    }

    // Payment success page
    @GetMapping("/success")
    public String paymentSuccess() {
        return "payment_success";  // templates/payment_success.html
    }

    // List all payments
    @GetMapping("/list")
    public String paymentList(Model model) {
        model.addAttribute("payments", paymentService.getAllPayments());
        return "payment_list";  // templates/payment_list.html
    }

    // Show edit payment form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Payment payment = paymentService.getPaymentById(id);
        model.addAttribute("payment", payment);
        return "edit_payment"; // templates/edit_payment.html
    }

    // Handle update
    @PostMapping("/update")
    public String updatePayment(@ModelAttribute Payment payment) {
        paymentService.savePayment(payment);
        return "redirect:/payment/list";
    }

    // Delete payment
    @GetMapping("/delete/{id}")
    public String deletePayment(@PathVariable("id") Long id) {
        paymentService.deletePayment(id);
        return "redirect:/payment/list";
    }
}

