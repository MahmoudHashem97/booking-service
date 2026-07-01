package com.booking.booking_service.southbound.mapper;

import com.booking.booking_service.dto.BookingRequest;
import com.booking.booking_service.dto.BookingResponse;
import com.booking.booking_service.southbound.client.EventReservationResponse;
import com.booking.booking_service.southbound.domain.Booking;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.time.LocalDate;
import java.time.LocalDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class BookingMapperTest {

    private final BookingMapper mapper = Mappers.getMapper(BookingMapper.class);

    @Test
    void toEntityMapsRequestAndReservedEventSnapshot() {
        LocalDate eventDate = LocalDate.now().plusDays(3);
        BookingRequest request = new BookingRequest();
        request.setEventId(10L);
        request.setUserName("Mahmoud Hashem");
        request.setUserEmail("mahmoud@example.com");
        request.setNoOfSeats(2);

        EventReservationResponse event = new EventReservationResponse();
        event.setEventId(10L);
        event.setEventName("Spring Conference");
        event.setEventDate(eventDate);

        Booking booking = mapper.toEntity(request, event);

        assertThat(booking.getId()).isNull();
        assertThat(booking.getEventId()).isEqualTo(10L);
        assertThat(booking.getEventName()).isEqualTo("Spring Conference");
        assertThat(booking.getEventDate()).isEqualTo(eventDate);
        assertThat(booking.getNoOfSeats()).isEqualTo(2);
        assertThat(booking.getUserName()).isEqualTo("Mahmoud Hashem");
        assertThat(booking.getUserEmail()).isEqualTo("mahmoud@example.com");
        assertThat(booking.getCreatedAt()).isNull();
        assertThat(booking.getUpdatedAt()).isNull();
    }

    @Test
    void toResponseMapsBooking() {
        LocalDateTime now = LocalDateTime.now();
        LocalDate eventDate = LocalDate.now().plusDays(3);
        Booking booking = new Booking();
        booking.setId(1L);
        booking.setEventId(10L);
        booking.setEventName("Spring Conference");
        booking.setEventDate(eventDate);
        booking.setNoOfSeats(2);
        booking.setUserName("Mahmoud Hashem");
        booking.setUserEmail("mahmoud@example.com");
        booking.setCreatedAt(now);
        booking.setUpdatedAt(now);

        BookingResponse response = mapper.toResponse(booking);

        assertThat(response.getId()).isEqualTo(1L);
        assertThat(response.getEventId()).isEqualTo(10L);
        assertThat(response.getEventName()).isEqualTo("Spring Conference");
        assertThat(response.getEventDate()).isEqualTo(eventDate);
        assertThat(response.getNoOfSeats()).isEqualTo(2);
        assertThat(response.getUserName()).isEqualTo("Mahmoud Hashem");
        assertThat(response.getUserEmail()).isEqualTo("mahmoud@example.com");
        assertThat(response.getCreatedAt()).isEqualTo(now);
        assertThat(response.getUpdatedAt()).isEqualTo(now);
    }
}
