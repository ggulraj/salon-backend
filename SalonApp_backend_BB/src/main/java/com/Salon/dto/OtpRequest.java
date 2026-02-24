package com.Salon.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Data;

@Data
public class OtpRequest 
{
    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;
}
