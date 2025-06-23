package com.appsoft1.project.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "payment_tbl")
public class Payment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long bookingId;

    private String cardNumber;

    private String cardHolderName;

    private String expiryDate; // changed from YearMonth to String

    private String cvv;
}
