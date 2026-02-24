package com.Salon.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaloonStaff {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String staffCode; // STAFF01, STAFF0

    private String name;
    
    @Email(message = "Invalid email format")
    @NotBlank(message = "Email must not be blank")
    @Column(unique = true, nullable = false)
    private String email;
    @Column(unique = true)
    private String number;
    private Double salary;
    private String address;
    private String city;
  
    @Builder.Default
    private Boolean isActive = true;   

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "saloon_id", nullable = false)
    private Saloon saloon;
}
