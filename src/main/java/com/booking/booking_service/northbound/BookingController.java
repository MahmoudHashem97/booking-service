package com.booking.booking_service.northbound;

import com.booking.booking_service.dto.BookingRequest;
import com.booking.booking_service.dto.BookingResponse;
import com.booking.booking_service.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class BookingController implements BookingApi
{

    private final BookingService bookingService;

    @Override
    public BookingResponse book(BookingRequest request)
    {
        return bookingService.book(request);
    }

    @Override
    public BookingResponse findById(Long id)
    {
        return bookingService.findById(id);
    }

    @Override
    public List<BookingResponse> findAll()
    {
        return bookingService.findAll();
    }

    @Override
    public void deleteByEventId(Long eventId)
    {
        bookingService.deleteByEventId(eventId);
    }
}
