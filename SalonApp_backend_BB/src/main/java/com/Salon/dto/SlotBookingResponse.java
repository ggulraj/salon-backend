package com.Salon.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalTime;

@Data
@Builder
public class SlotBookingResponse {

    private boolean booked;       
    private String message;
    private String totalPrice;
    private String bookingDate;
    private String bookingTime;
    private LocalTime requestedStartTime;
    private LocalTime nextAvailableTime;
}
