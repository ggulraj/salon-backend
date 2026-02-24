package com.Salon.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SaloonRegisterRequest {

    @NotBlank(message = "Saloon name is required")
    @Size(min = 3, message = "Saloon name must be at least 3 characters")
    private String name;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone number must be valid" )
    private String number;

    @NotBlank(message = "Address is required")
    @Size(min = 3, message = "Saloon Address must be at least 3 characters")
    private String address;
    
    @NotBlank(message = "City is required")
    @Size(min = 3, message = "City name must be at least 3 characters")
    private String city;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @Size(min = 5, message = "Password must be at least 5 characters")
    private String password;
}
