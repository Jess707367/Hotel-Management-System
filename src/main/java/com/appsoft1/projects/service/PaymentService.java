package com.appsoft1.projects.service;

import com.appsoft1.project.model.Payment;
import java.util.List;

public interface PaymentService {
	 List<Payment> getAllPayments();
	    Payment savePayment(Payment payment);
	    Payment getPaymentById(Long id);
	    void deletePayment(Long id);
	    }

