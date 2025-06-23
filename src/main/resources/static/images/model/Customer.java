package com.appsoft1.project.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
@Data
@Entity
@Table(name="customer_tble")
public class Customer {
	     @Id
	     @GeneratedValue(strategy=GenerationType.IDENTITY)
	    private int customerId;
	    private String name;
	    private String email;

	   
	}



