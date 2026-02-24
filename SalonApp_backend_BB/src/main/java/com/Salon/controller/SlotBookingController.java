package com.Salon.controller;

import com.Salon.dto.ReviewRequest;
import com.Salon.dto.SlotBookingRequest;
import com.Salon.dto.SlotBookingResponse;
import com.Salon.services.SlotBookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/slot-booking")
@RequiredArgsConstructor
public class SlotBookingController {

    private final SlotBookingService slotBookingService;

    @PostMapping("/book")
    public ResponseEntity<SlotBookingResponse> bookSlot(
            @Valid @RequestBody SlotBookingRequest request) {

        return ResponseEntity.ok(
                slotBookingService.bookSlot(request)
        );
    }
    
    
    @PatchMapping("/update/{bookingId}")
    public ResponseEntity<SlotBookingResponse> updateBooking(
            @PathVariable("bookingId") Long bookingId,
            @RequestBody SlotBookingRequest request) {

        SlotBookingResponse response =
                slotBookingService.updateBooking(bookingId, request);

        return ResponseEntity.ok(response);
    }
    
    
    @GetMapping("/my-booking")
    public ResponseEntity<List<SlotBookingResponse>> getMyBookings() {
        return ResponseEntity.ok(slotBookingService.getMyBookings());
    }

    
    @DeleteMapping("/cancel/{bookingId}")
    public ResponseEntity<SlotBookingResponse> cancelBooking(
            @PathVariable Long bookingId) {

        return ResponseEntity.ok(
                slotBookingService.cancelBooking(bookingId)
        );
    }
    
    @PatchMapping("/review/{bookingId}")
    public ResponseEntity<String> updateReview(@PathVariable("bookingId") Long id,
    										   @Valid @RequestBody ReviewRequest request) 
    {
        String response = slotBookingService.updateReview(id,request);
        return ResponseEntity.ok(response);
    }


}


