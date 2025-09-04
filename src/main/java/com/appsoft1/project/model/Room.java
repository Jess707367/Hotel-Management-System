package com.appsoft1.project.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "room_tbl")
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  

    private String title;

    private String description;

    private double roomprice;

    private boolean available;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public double getRoomprice() {
		return roomprice;
	}

	public void setRoomprice(double roomprice) {
		this.roomprice = roomprice;
	}

	public boolean isAvailable() {
		return available;
	}

	public void setAvailable(boolean available) {
		this.available = available;
	}
    
    

}
