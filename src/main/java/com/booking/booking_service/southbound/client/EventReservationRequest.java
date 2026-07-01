package com.booking.booking_service.southbound.client;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EventReservationRequest
{
    Integer noOfSeats;
    Long eventId;
}
