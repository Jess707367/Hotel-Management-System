package com.appsoft1.project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name="Payment_tbl")
public class Payment {
	@Id  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookingId;

    private String cardNumber;

    private String cardHolderName;

    private String expiryDate; // store as "YYYY-MM"

    private String cvv;


}
