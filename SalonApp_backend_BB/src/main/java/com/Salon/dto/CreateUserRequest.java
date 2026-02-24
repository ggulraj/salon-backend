package com.Salon.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class CreateUserRequest {

    @NotBlank(message = "Name is required")
    @Size(min = 2, message = "Name must be at least 2 characters")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Password is required")
    @Size(min = 5, message = "Password must be at least 5 characters")
    private String password;

    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Phone number must be valid"
    )
    private String number;
    
    @NotBlank(message = "Address is required")
    @Size(min = 3, message = "Address must be at least 3 characters")
    private String Address;
    
    
    @NotBlank(message = "City is required")
    @Size(min = 3, message = "city must be at least 3 characters")
    private String city;
}
