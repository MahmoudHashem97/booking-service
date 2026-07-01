package com.booking.booking_service.exception;

public record ApiError(
        int status,
        String errorCode,
        String message
)
{
}
