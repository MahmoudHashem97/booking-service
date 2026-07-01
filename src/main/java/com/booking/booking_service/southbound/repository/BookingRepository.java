package com.booking.booking_service.southbound.repository;

import com.booking.booking_service.southbound.domain.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long>
{
    void deleteByEventId(Long eventId);
}
