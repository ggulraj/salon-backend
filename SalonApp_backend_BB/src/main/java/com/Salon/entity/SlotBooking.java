package com.Salon.entity;


import jakarta.persistence.*;

import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import com.Salon.common_response.BookingStatus;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SlotBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate bookingDate;

    private LocalTime startTime;

    private LocalTime endTime;

    // ✅ LIST direct save hogi JSON column me
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(columnDefinition = "json")
    private List<String> services;

    private Double totalPrice;

    private Long userId;

    private Long saloonId;
    
    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    private Integer review; // 1 to 10

}
