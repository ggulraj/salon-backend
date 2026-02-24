package com.Salon.repository;

import com.Salon.common_response.BookingStatus;
import com.Salon.entity.SlotBooking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface SlotBookingRepository extends JpaRepository<SlotBooking, Long> 
{

	List<SlotBooking> findByBookingDateAndSaloonId(LocalDate bookingDate, Long saloonId);
	
	 List<SlotBooking>  findByUserId(Long id);
	 
	 Optional<SlotBooking> findByIdAndUserId(Long bookingId, Long userId);

	 List<SlotBooking> findByBookingDateAndStatus(LocalDate yesterday, BookingStatus queue);

}
