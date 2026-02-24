package com.Salon.dto;

import lombok.Data;


import com.Salon.common_response.BookingStatus;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ReviewRequest {

//	 @Enumerated(EnumType.STRING)
	    private BookingStatus status;
	 
    @NotNull(message = "Review rating is required")
    @Min(value = 1, message = "Review must be at least 1")
    @Max(value = 10, message = "Review cannot be more than 10")
    private Integer review;
}

