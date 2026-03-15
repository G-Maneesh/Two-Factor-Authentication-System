package com.auth.two_factor_auth_backend.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.auth.two_factor_auth_backend.model.Otp;
import com.auth.two_factor_auth_backend.repository.OtpRepository;

@Service
public class OtpService {

    @Autowired
    private OtpRepository otpRepository;

    @Autowired
    private EmailService emailService;

    public String generateOtp(String username, String email) {

        // delete old OTP first
        otpRepository.deleteByUsername(username);

        Random random = new Random();
        int otpValue = 100000 + random.nextInt(900000);
        String otp = String.valueOf(otpValue);

        Otp otpEntity = new Otp();
        otpEntity.setUsername(username);
        otpEntity.setOtp(otp);
        otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));

        otpRepository.save(otpEntity);

        emailService.sendOtpEmail(email, otp);

        return otp;
    }

    public boolean verifyOtp(String username, String otp) {

        Otp storedOtp = otpRepository.findByUsername(username);

        if (storedOtp == null) {
            return false;
        }

        if (storedOtp.getExpiryTime().isBefore(LocalDateTime.now())) {
            otpRepository.deleteByUsername(username);
            return false;
        }

        boolean isValid = storedOtp.getOtp().equals(otp);

        if (isValid) {
            otpRepository.deleteByUsername(username);
        }

        return isValid;
    }
}