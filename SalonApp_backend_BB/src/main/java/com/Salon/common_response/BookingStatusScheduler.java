package com.Salon.common_response;

import java.time.LocalDate;

import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.Salon.common_response.BookingStatus;
import com.Salon.repository.SlotBookingRepository;
import com.Salon.entity.SlotBooking;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class BookingStatusScheduler {

    private final SlotBookingRepository slotBookingRepository;

    //Every day at 12:00 AM
    @Scheduled(cron = "0 0 0 * * ?")
    public void autoMarkBookingsAsDone() {

        LocalDate yesterday = LocalDate.now().minusDays(1);

        List<SlotBooking> pendingBookings =
                slotBookingRepository.findByBookingDateAndStatus(
                        yesterday,
                        BookingStatus.QUEUE);

        for (SlotBooking booking : pendingBookings) {
            booking.setStatus(BookingStatus.DONE);
        }

        slotBookingRepository.saveAll(pendingBookings);

        System.out.println("Auto-completed bookings: " + pendingBookings.size());
    }
}
