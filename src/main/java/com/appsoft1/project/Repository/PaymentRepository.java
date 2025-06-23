package com.appsoft1.project.Repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.appsoft1.project.model.Payment;


public interface PaymentRepository extends JpaRepository<Payment, Long> {

}
