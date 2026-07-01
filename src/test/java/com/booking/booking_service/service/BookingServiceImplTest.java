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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceImplTest
{
    private static final LocalDate EVENT_DATE = LocalDate.of(2026, 7, 20);

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private BookingMapper bookingMapper;

    @Mock
    private EventClient eventClient;

    @InjectMocks
    private BookingServiceImpl bookingService;

    @Test
    void bookShouldCreateBookingWhenEventReservationSucceeds()
    {
        BookingRequest request = bookingRequest();
        EventReservationResponse reservation = eventReservation();
        Booking booking = booking(1L);
        BookingResponse response = bookingResponse(1L);

        when(eventClient.reserveSeats(any(EventReservationRequest.class))).thenReturn(reservation);
        when(bookingMapper.toEntity(request, reservation)).thenReturn(booking);
        when(bookingRepository.save(booking)).thenReturn(booking);
        when(bookingMapper.toResponse(booking)).thenReturn(response);

        BookingResponse result = bookingService.book(request);

        assertThat(result).isEqualTo(response);

        ArgumentCaptor<EventReservationRequest> reservationRequest =
                ArgumentCaptor.forClass(EventReservationRequest.class);
        verify(eventClient).reserveSeats(reservationRequest.capture());
        assertThat(reservationRequest.getValue().getEventId()).isEqualTo(request.getEventId());
        assertThat(reservationRequest.getValue().getNoOfSeats()).isEqualTo(request.getNoOfSeats());

        verify(bookingMapper).toEntity(request, reservation);
        verify(bookingRepository).save(booking);
        verify(bookingMapper).toResponse(booking);
    }

    @Test
    void bookShouldPropagateEventReservationError()
    {
        BookingRequest request = bookingRequest();
        BusinessException eventError = new BusinessException(
                HttpStatus.BAD_REQUEST,
                "EVENT_NOT_AVAILABLE",
                "event not available right now");

        when(eventClient.reserveSeats(any(EventReservationRequest.class))).thenThrow(eventError);

        assertThatThrownBy(() -> bookingService.book(request))
                .isSameAs(eventError);

        verify(eventClient).reserveSeats(any(EventReservationRequest.class));
        verifyNoInteractions(bookingMapper);
        verifyNoInteractions(bookingRepository);
    }

    @Test
    void findAllShouldReturnBookings()
    {
        List<Booking> bookings = List.of(booking(1L), booking(2L));
        List<BookingResponse> responses = List.of(bookingResponse(1L), bookingResponse(2L));

        when(bookingRepository.findAll()).thenReturn(bookings);
        when(bookingMapper.toResponse(bookings)).thenReturn(responses);

        List<BookingResponse> result = bookingService.findAll();

        assertThat(result).isEqualTo(responses);
        verify(bookingRepository).findAll();
        verify(bookingMapper).toResponse(bookings);
    }

    @Test
    void findByIdShouldReturnBookingWhenFound()
    {
        Long id = 15L;
        Booking booking = booking(id);
        BookingResponse response = bookingResponse(id);

        when(bookingRepository.findById(id)).thenReturn(Optional.of(booking));
        when(bookingMapper.toResponse(booking)).thenReturn(response);

        BookingResponse result = bookingService.findById(id);

        assertThat(result).isEqualTo(response);
        verify(bookingRepository).findById(id);
        verify(bookingMapper).toResponse(booking);
    }

    @Test
    void findByIdShouldThrowWhenBookingIsNotFound()
    {
        Long id = 404L;

        when(bookingRepository.findById(id)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> bookingService.findById(id))
                .isInstanceOf(BusinessException.class)
                .hasMessage("Booking not found")
                .extracting("status", "errorCode")
                .containsExactly(HttpStatus.NOT_FOUND, "BOOKING_NOT_FOUND");

        verify(bookingRepository).findById(id);
        verifyNoInteractions(bookingMapper);
    }

    @Test
    void deleteByEventIdShouldDeleteBookingsForEvent()
    {
        Long eventId = 10L;

        bookingService.deleteByEventId(eventId);

        verify(bookingRepository).deleteByEventId(eventId);
        verifyNoInteractions(bookingMapper);
        verifyNoInteractions(eventClient);
    }

    private BookingRequest bookingRequest()
    {
        BookingRequest request = new BookingRequest();
        request.setEventId(10L);
        request.setUserName("Mahmoud Hashem");
        request.setUserEmail("mahmoud@example.com");
        request.setNoOfSeats(2);
        return request;
    }

    private EventReservationResponse eventReservation()
    {
        EventReservationResponse response = new EventReservationResponse();
        response.setEventId(10L);
        response.setEventName("Spring Conference");
        response.setEventDate(EVENT_DATE);
        return response;
    }

    private Booking booking(Long id)
    {
        Booking booking = new Booking();
        booking.setId(id);
        booking.setEventId(10L);
        booking.setEventName("Spring Conference");
        booking.setEventDate(EVENT_DATE);
        booking.setNoOfSeats(2);
        booking.setUserName("Mahmoud Hashem");
        booking.setUserEmail("mahmoud@example.com");
        return booking;
    }

    private BookingResponse bookingResponse(Long id)
    {
        BookingResponse response = new BookingResponse();
        response.setId(id);
        response.setEventId(10L);
        response.setEventName("Spring Conference");
        response.setEventDate(EVENT_DATE);
        response.setNoOfSeats(2);
        response.setUserName("Mahmoud Hashem");
        response.setUserEmail("mahmoud@example.com");
        return response;
    }
}
