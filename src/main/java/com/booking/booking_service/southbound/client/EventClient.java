package com.booking.booking_service.southbound.client;

import com.booking.booking_service.exception.BusinessException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientResponseException;

@Component
@RequiredArgsConstructor
public class EventClient
{

    private final RestClient eventServiceRestClient;

    public EventReservationResponse reserveSeats(EventReservationRequest eventReservationRequest)
    {
        try
        {
            EventReservationResponse response = eventServiceRestClient
                    .post()
                    .uri("/api/v1/events/reserve")
                    .body(eventReservationRequest)
                    .retrieve()
                    .body(EventReservationResponse.class);

            if (response == null)
            {
                throw new BusinessException(
                        HttpStatus.BAD_REQUEST,
                        "EVENT_NOT_AVAILABLE",
                        "event not available right now"
                );
            }

            return response;
        } catch (RestClientResponseException exception)
        {
            throw new BusinessException(
                    HttpStatus.BAD_REQUEST,
                    "EVENT_NOT_AVAILABLE",
                    "event not available right now"
            );
        }
    }
}
