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

}
