package com.Salon.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class VerifyOtpRequest {
    @NotBlank(message = "Email required")
    private String email;

    @NotBlank(message = "OTP required")
    private String otp;
}