package com.Salon.serviceIMPL;

import com.Salon.common_response.BookingStatus;
import com.Salon.dto.ReviewRequest;
import com.Salon.dto.SlotBookingRequest;
import com.Salon.dto.SlotBookingResponse;
import com.Salon.entity.Saloon;
import com.Salon.entity.SaloonPrice;
import com.Salon.entity.SlotBooking;
import com.Salon.entity.User;
import com.Salon.exceptions.NotFoundException;
import com.Salon.repository.SaloonPriceRepository;
import com.Salon.repository.SaloonRepository;
import com.Salon.repository.SlotBookingRepository;
import com.Salon.repository.UserRepository;
import com.Salon.services.SlotBookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SlotBookingServiceImpl implements SlotBookingService {

    private final SlotBookingRepository slotBookingRepository;
    private final UserRepository userRepository;
    private final SaloonPriceRepository saloonPriceRepository;
    private final SaloonRepository saloonRepository;

    private static final LocalTime OPENING_TIME = LocalTime.of(10, 0);

    @Override
    public SlotBookingResponse bookSlot(SlotBookingRequest request) {

        // 1️⃣ Validate opening time
        if (request.getStartTime().isBefore(OPENING_TIME)) {
            return SlotBookingResponse.builder()
                    .booked(false)
                    .message("Booking allowed after 10:00 AM only")
                    .requestedStartTime(request.getStartTime())
                    .build();
        }

        // 2️⃣ Fetch logged-in user
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 3️⃣ Fetch SaloonPrice config
        Saloon saloon = saloonRepository.findById(request.getSaloonId())
                .orElseThrow(() -> new NotFoundException("Saloon not found"));

        SaloonPrice saloonPrice = saloonPriceRepository.findBySaloon(saloon)
                .orElseThrow(() -> new NotFoundException("Saloon price not found"));

        // 4️⃣ Calculate total price & duration
        int totalDuration = 0;
        double totalPrice = 0;

        for (String service : request.getServices()) {

            switch (service.toLowerCase()) {

                case "hair":
                    totalDuration += 15;
                    totalPrice += saloonPrice.getHairPrice();
                    break;

                case "beard":
                    totalDuration += 15;
                    totalPrice += saloonPrice.getBeardPrice();
                    break;

                case "massage":
                    totalDuration += 20;
                    totalPrice += saloonPrice.getMassagePrice();
                    break;

                case "facial":
                    totalDuration += 25;
                    totalPrice += saloonPrice.getFacialPrice();
                    break;
            }
        }

        // 5️⃣ Calculate end time
        LocalTime endTime = request.getStartTime().plusMinutes(totalDuration);

        // 6️⃣ Check overlapping bookings for the day (saloon wise)
        List<SlotBooking> bookings =
                slotBookingRepository.findByBookingDateAndSaloonId(
                        request.getBookingDate(),
                        request.getSaloonId());

        for (SlotBooking booking : bookings) {

            boolean overlap =
                    request.getStartTime().isBefore(booking.getEndTime()) &&
                    endTime.isAfter(booking.getStartTime());

            if (overlap) {

                return SlotBookingResponse.builder()
                        .booked(false)
                        .message("Time slot not available")
                        .requestedStartTime(request.getStartTime())
                        .nextAvailableTime(booking.getEndTime())
                        .build();
            }
        }

        // 7️⃣ Save booking
        SlotBooking slotBooking = SlotBooking.builder()
                .bookingDate(request.getBookingDate())
                .startTime(request.getStartTime())
                .endTime(endTime)
                .services(request.getServices())
                .saloonId(request.getSaloonId())
                .userId(user.getId())
                .totalPrice(totalPrice)
                .status(BookingStatus.QUEUE)   // ✅ ADD THIS
                .review(null)              
                .build();

        slotBookingRepository.save(slotBooking);

        // 8️⃣ Return response
        return SlotBookingResponse.builder()
                .booked(true)
                .message("Time slot booked successfully")
                .totalPrice(String.valueOf(totalPrice))
                .bookingDate(request.getBookingDate().toString())
                .bookingTime(request.getStartTime().toString())
                .requestedStartTime(request.getStartTime())
                .nextAvailableTime(null)
                .build();
    }

    
    
    
    @Override
    public SlotBookingResponse updateBooking(Long bookingId,
                                             SlotBookingRequest request) {

        SlotBooking booking = slotBookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        // 1️⃣ Calculate new duration & price
        int duration = calculateDuration(request.getServices());
        double totalPrice = calculatePrice(request.getServices(), request.getSaloonId());

        LocalDate date = request.getBookingDate();
        Long saloonId = request.getSaloonId();

        LocalTime requestedStart = request.getStartTime();
        LocalTime finalStart = requestedStart;
        LocalTime finalEnd = finalStart.plusMinutes(duration);

        // 2️⃣ Get all bookings of that saloon (except current one)
        List<SlotBooking> bookings =
                slotBookingRepository
                        .findByBookingDateAndSaloonId(date, saloonId)
                        .stream()
                        .filter(b -> !b.getId().equals(bookingId))
                        .sorted((a, b) -> a.getStartTime().compareTo(b.getStartTime()))
                        .toList();

        // 3️⃣ Smart slot adjustment
        for (SlotBooking b : bookings) {

            boolean overlap =
                    finalStart.isBefore(b.getEndTime()) &&
                    finalEnd.isAfter(b.getStartTime());

            if (overlap) {
                // move booking after this slot
                finalStart = b.getEndTime();
                finalEnd = finalStart.plusMinutes(duration);
            }
        }

        // 4️⃣ Update booking
        booking.setBookingDate(date);
        booking.setStartTime(finalStart);
        booking.setEndTime(finalEnd);
        booking.setServices(request.getServices());
        booking.setTotalPrice(totalPrice);

        slotBookingRepository.save(booking);

        return SlotBookingResponse.builder()
                .booked(true)
                .message(finalStart.equals(requestedStart)
                        ? "Booking updated successfully"
                        : "Time adjusted to next available slot")
                .bookingDate(date.toString())
                .bookingTime(finalStart.toString())
                .requestedStartTime(requestedStart)
                .nextAvailableTime(
                        finalStart.equals(requestedStart) ? null : finalStart
                )
                .totalPrice(String.valueOf(totalPrice))
                .build();
    }

    

    
    @Override
    public List<SlotBookingResponse> getMyBookings() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        List<SlotBooking> bookings =
                slotBookingRepository.findByUserId(user.getId());

        List<SlotBookingResponse> responseList = new ArrayList<>();

        for (SlotBooking booking : bookings) {

            responseList.add(
                    SlotBookingResponse.builder()
                            .booked(true)
                            .bookingDate(booking.getBookingDate().toString())
                            .bookingTime(booking.getStartTime().toString())
                            .totalPrice(String.valueOf(booking.getTotalPrice()))
                            .message("Booking history")
                            .build()
            );
        }

        return responseList;
    }
    
    
    @Override
    public SlotBookingResponse cancelBooking(Long bookingId) {

        SlotBooking booking = slotBookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        double totalAmount = booking.getTotalPrice();

        double deduction = totalAmount * 0.05;   // 5% cut
        double refundAmount = totalAmount - deduction;

        slotBookingRepository.delete(booking);

        return SlotBookingResponse.builder()
                .booked(false)
                .message("Booking cancelled successfully")
                .totalPrice("Refund Amount: " + refundAmount)
                .build();
    }
    
    @Override
    public String updateReview(Long bookingId, ReviewRequest request) {

        // 1️⃣ JWT → Email
        String email = SecurityContextHolder.getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 2️⃣ Booking fetch
        SlotBooking booking = slotBookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("No booking found"));

        // 3️⃣ Ownership check
        if (!booking.getUserId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized access");
        }

        // 4️⃣ If date passed & still QUEUE → auto DONE
        if (booking.getBookingDate().isBefore(LocalDate.now())
                && booking.getStatus() == BookingStatus.QUEUE) {

            booking.setStatus(BookingStatus.DONE);
        }

        // 5️⃣ If still QUEUE (same day case)
        if (booking.getStatus() == BookingStatus.QUEUE) {

            if (request.getStatus() == null ||
                request.getStatus() != BookingStatus.DONE) {

                throw new RuntimeException(
                        "You must mark booking as DONE before submitting review");
            }

            booking.setStatus(BookingStatus.DONE);
        }

        // 6️⃣ Now only DONE allowed
        if (booking.getStatus() != BookingStatus.DONE) {
            throw new RuntimeException("Booking not completed yet");
        }

        // 7️⃣ Duplicate review check
        if (booking.getReview() != null) {
            throw new RuntimeException("Review already submitted");
        }

        booking.setReview(request.getReview());

        slotBookingRepository.save(booking);

        return "Review submitted successfully";
    }


    
    
    
    
private LocalTime findNextAvailableTime(LocalDate date, Long saloonId, int duration) {

    List<SlotBooking> bookings =
            slotBookingRepository.findByBookingDateAndSaloonId(date, saloonId);

    bookings.sort((a, b) -> a.getStartTime().compareTo(b.getStartTime()));

    LocalTime current = LocalTime.of(10, 0); // Opening time

    for (SlotBooking b : bookings) {

        if (current.plusMinutes(duration).isBefore(b.getStartTime())) {
            return current;
        }

        current = b.getEndTime();
    }

    return current;
}

private double calculatePrice(List<String> services, Long saloonId) {

    Saloon saloon = saloonRepository.findById(saloonId)
            .orElseThrow(() -> new RuntimeException("Saloon not found"));

    SaloonPrice saloonPrice = saloonPriceRepository.findBySaloon(saloon)
            .orElseThrow(() -> new RuntimeException("Saloon price not found"));

    double totalPrice = 0;

    for (String service : services) {

        switch (service.toLowerCase()) {

            case "hair":
                totalPrice += saloonPrice.getHairPrice();
                break;

            case "beard":
                totalPrice += saloonPrice.getBeardPrice();
                break;

            case "massage":
                totalPrice += saloonPrice.getMassagePrice();
                break;

            case "facial":
                totalPrice += saloonPrice.getFacialPrice();
                break;

            case "colour":
                totalPrice += saloonPrice.getHairColourPrice();
                break;
        }
    }

    return totalPrice;
}

private int calculateDuration(List<String> services) {

    int totalDuration = 0;

    for (String service : services) {

        switch (service.toLowerCase()) {

            case "hair":
                totalDuration += 15;
                break;

            case "beard":
                totalDuration += 15;
                break;

            case "massage":
                totalDuration += 20;
                break;

            case "facial":
                totalDuration += 25;
                break;

            case "colour":
                totalDuration += 30;
                break;
        }
    }

    return totalDuration;
}







}
