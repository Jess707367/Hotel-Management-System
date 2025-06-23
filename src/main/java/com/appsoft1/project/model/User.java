package com.appsoft1.project.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "usr_tbl")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String fname;
    private String lname;
    private String username;
    private String password;
    private String role;

    // ✅ Add this method to fix the error
    public boolean isAdmin() {
        return "ADMIN".equalsIgnoreCase(this.role);
    }
}
