package com.booking.booking_service.dto;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
public class BookingResponse
{

    private Long id;
    private Long eventId;
    private String eventName;
    private LocalDate eventDate;
    private Integer noOfSeats;
    private String userName;
    private String userEmail;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
