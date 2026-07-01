package com.booking.booking_service.northbound;

import com.booking.booking_service.dto.BookingRequest;
import com.booking.booking_service.dto.BookingResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Booking API", description = "API for managing bookings")
@Validated
@RequestMapping("/api/v1/bookings")
public interface BookingApi
{

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    BookingResponse book(@Valid @RequestBody BookingRequest request);

    @GetMapping("/{id}")
    BookingResponse findById(@PathVariable Long id);

    @GetMapping
    List<BookingResponse> findAll();

    @DeleteMapping("/events/{eventId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteByEventId(@PathVariable Long eventId);
}
