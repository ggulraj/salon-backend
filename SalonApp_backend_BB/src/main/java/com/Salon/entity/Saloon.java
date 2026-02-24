package com.Salon.entity;

import java.util.List;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

@Entity
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Saloon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Saloon name is mandatory")
    @Size(min = 3, message = "Saloon name must be at least 3 characters")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    @Column(nullable = false, unique = true)
    private String email;
    
    @NotBlank(message = "Password is mandatory")
    @Column(nullable = false, unique = true)
    private String password;
    

    @NotBlank(message = "Phone number is mandatory")
    @Pattern(regexp = "^[6-9][0-9]{9}$", message = "Phone number must be valid")
    @Column(nullable = false)
    private String number;

    @NotBlank(message = "Address is mandatory")
    @Column(nullable = false)
    private String address;
    
    @NotBlank(message = "City is mandatory")
    @Column(nullable = false)
    private String city;

    @NotNull(message = "Active status is mandatory")
    @Column(nullable = false)
    private Boolean active;
    
    @OneToMany(mappedBy = "saloon", cascade = CascadeType.ALL)
    private List<SaloonStaff> staffList;
}
