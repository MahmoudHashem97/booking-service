package com.booking.booking_service.service;

import com.booking.booking_service.dto.BookingRequest;
import com.booking.booking_service.dto.BookingResponse;

import java.util.List;

public interface BookingService
{

    BookingResponse book(BookingRequest request);

    BookingResponse findById(Long id);

    List<BookingResponse> findAll();

    void deleteByEventId(Long eventId);
}
