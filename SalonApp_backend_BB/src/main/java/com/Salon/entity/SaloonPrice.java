package com.Salon.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SaloonPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long hairPrice;

    @Column(nullable = false)
    private Long beardPrice;

    private Long massagePrice;
    private Long scrubPrice;
    private Long hairColourPrice;
    private Long shineHairColourPrice;
    private Long facialPrice;
    
    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "saloon_id", nullable = false, unique = true)
    private Saloon saloon;
}
