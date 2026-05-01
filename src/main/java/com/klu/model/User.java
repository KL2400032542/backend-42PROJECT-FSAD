package com.klu.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String un;
    private String email;
    private String pw;
    private String role;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUn() { return un; }
    public void setUn(String un) { this.un = un; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPw() { return pw; }
    public void setPw(String pw) { this.pw = pw; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}