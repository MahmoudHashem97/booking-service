package com.booking.booking_service.southbound.mapper;

import com.booking.booking_service.dto.BookingRequest;
import com.booking.booking_service.dto.BookingResponse;
import com.booking.booking_service.southbound.client.EventReservationResponse;
import com.booking.booking_service.southbound.domain.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookingMapper
{

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "eventName", source = "event.eventName")
    @Mapping(target = "eventDate", source = "event.eventDate")
    @Mapping(target = "eventId", source = "request.eventId")
    @Mapping(target = "noOfSeats", source = "request.noOfSeats")
    @Mapping(target = "userName", source = "request.userName")
    @Mapping(target = "userEmail", source = "request.userEmail")
    @Mapping(target = "createdAt", ignore = true)
    @Mapping(target = "updatedAt", ignore = true)
    Booking toEntity(BookingRequest request, EventReservationResponse event);

    BookingResponse toResponse(Booking booking);

    List<BookingResponse> toResponse(List<Booking> bookings);
}
