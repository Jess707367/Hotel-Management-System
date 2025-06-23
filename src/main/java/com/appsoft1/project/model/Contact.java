package com.appsoft1.project.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "contact_message_tbl")
public class Contact {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;

	    private String email;

	    private String phone;

	    @Column(length = 1000) // Increases the capacity for long messages
	    private String message;
	}



