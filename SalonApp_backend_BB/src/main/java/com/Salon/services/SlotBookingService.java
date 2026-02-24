package com.Salon.services;

import java.util.List;


import com.Salon.dto.ReviewRequest;
import com.Salon.dto.SlotBookingRequest;
import com.Salon.dto.SlotBookingResponse;

public interface SlotBookingService {

    SlotBookingResponse bookSlot(SlotBookingRequest request);
    SlotBookingResponse updateBooking(Long bookingId, SlotBookingRequest request);
    public List<SlotBookingResponse> getMyBookings();
    public SlotBookingResponse cancelBooking(Long bookingId);
    
   public String updateReview(Long bookingId, ReviewRequest request);
}
