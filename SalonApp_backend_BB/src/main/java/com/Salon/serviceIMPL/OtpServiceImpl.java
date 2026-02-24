package com.Salon.serviceIMPL;

import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Salon.dto.OtpRequest;
import com.Salon.dto.VerifyOtpRequest;
import com.Salon.entity.OTP;
import com.Salon.repository.OtpRepository;
import com.Salon.services.EmailService;
import com.Salon.services.OtpService;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;

@Service
@RequiredArgsConstructor
public class OtpServiceImpl implements OtpService {

    private final OtpRepository otpRepository;
    private final JavaMailSender mailSender;

    @Override
    public void sendOtp(OtpRequest request) {

        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        OTP entity = OTP.builder()
                .email(request.getEmail())
                .otp(otp)
                .createdAt(LocalDateTime.now())
                .expiryTime(LocalDateTime.now().plusMinutes(5))
                .build();

        otpRepository.save(entity);

        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(request.getEmail());
        msg.setSubject("OTP Verification");
        msg.setText("Your OTP is: " + otp + " (valid for 5 minutes)");
        mailSender.send(msg);
    }

    @Override
    public void verifyOtp(VerifyOtpRequest request) {

        OTP saved = otpRepository.findTopByEmailOrderByCreatedAtDesc(request.getEmail())
                .orElseThrow(() -> new RuntimeException("OTP not found"));

        if (saved.getExpiryTime().isBefore(LocalDateTime.now()))
            throw new RuntimeException("OTP expired");

        if (!saved.getOtp().equals(request.getOtp()))
            throw new RuntimeException("Invalid OTP");

        otpRepository.deleteByEmail(request.getEmail());
    }
}
