package com.auth.two_factor_auth_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import com.auth.two_factor_auth_backend.model.Otp;

public interface OtpRepository extends JpaRepository<Otp, Long> {

    Otp findByUsername(String username);

    @Transactional
    void deleteByUsername(String username);
}