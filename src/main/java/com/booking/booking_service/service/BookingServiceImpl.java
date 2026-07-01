package com.booking.booking_service.service;

import com.booking.booking_service.dto.BookingRequest;
import com.booking.booking_service.dto.BookingResponse;
import com.booking.booking_service.exception.BusinessException;
import com.booking.booking_service.southbound.client.EventClient;
import com.booking.booking_service.southbound.client.EventReservationRequest;
import com.booking.booking_service.southbound.client.EventReservationResponse;
import com.booking.booking_service.southbound.domain.Booking;
import com.booking.booking_service.southbound.mapper.BookingMapper;
import com.booking.booking_service.southbound.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService
{

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;
    private final EventClient eventClient;

    @Override
    @Transactional
    public BookingResponse book(BookingRequest request)
    {
        EventReservationRequest eventReservationRequest = EventReservationRequest.builder()
                .eventId(request.getEventId()).noOfSeats(request.getNoOfSeats())
                .build();
        EventReservationResponse eventReservationResponse = eventClient.reserveSeats(eventReservationRequest);
        Booking booking = bookingMapper.toEntity(request, eventReservationResponse);
        return bookingMapper.toResponse(bookingRepository.save(booking));
    }

    @Override
    public BookingResponse findById(Long id)
    {
        return bookingMapper.toResponse(getBooking(id));
    }

    @Override
    public List<BookingResponse> findAll()
    {
        return bookingMapper.toResponse(bookingRepository.findAll());
    }

    @Override
    @Transactional
    public void deleteByEventId(Long eventId)
    {
        bookingRepository.deleteByEventId(eventId);
    }

    private Booking getBooking(Long id)
    {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new BusinessException(HttpStatus.NOT_FOUND, "BOOKING_NOT_FOUND", "Booking not found"));
    }
}
