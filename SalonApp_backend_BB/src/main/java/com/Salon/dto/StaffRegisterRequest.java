package com.Salon.dto;

import jakarta.persistence.Column;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class StaffRegisterRequest 
{

    @NotBlank(message = "Staff name is required")
    private String name;
    
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email must not be blank")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Phone number must be valid"
    )
    private String number;
    
    @Column(unique = true)
    private String staffCode;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than 0")
    private Double salary;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "City is required")
    private String city;

    
}
