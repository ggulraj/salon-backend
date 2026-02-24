package com.Salon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name must not be blank")
    @Size(min = 2, message = "Name must contain at least 2 characters")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email must not be blank")
    @Column(unique = true, nullable = false)
    private String email;

    @NotBlank(message = "Password must not be blank")
    @Size(min = 6, message = "Password must contain at least 6 characters")
    private String password;

    @NotBlank(message = "Phone number must not be blank")
    @Pattern(
        regexp = "^[6-9][0-9]{9}$",
        message = "Phone number must be 10 digits and start with 6,7,8 or 9"
    )
    @Column(length = 10)
    private String number;
    
    
    @NotBlank(message = "Address is required")
    @Size(min = 3, message = "Address must be at least 3 characters")
    private String Address;
    
    
    @NotBlank(message = "City is required")
    @Size(min = 3, message = "city must be at least 3 characters")
    private String city;
}
