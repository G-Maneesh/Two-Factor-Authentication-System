package com.auth.two_factor_auth_backend.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Otp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String otp;

    private LocalDateTime expiryTime;   // NEW FIELD

    public Otp() {}

    public Long getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getOtp() {
        return otp;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }

    public LocalDateTime getExpiryTime() {     // NEW GETTER
        return expiryTime;
    }

    public void setExpiryTime(LocalDateTime expiryTime) {   // NEW SETTER
        this.expiryTime = expiryTime;
    }
}