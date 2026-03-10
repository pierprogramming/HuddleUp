package com.huddleup.Controller;

import com.huddleup.Mappers.BookingMapper;
import com.huddleup.Model.CreateBookingRequest;
import com.huddleup.Model.dtos.CreateBookingRequestDto;
import com.huddleup.Model.dtos.CreateBookingResponseDto;
import com.huddleup.Model.entities.Booking;
import com.huddleup.Service.BookingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(params = "/api/v1/bookings")
public class BookingController {
    private final BookingMapper bookingMapper;
    private final BookingService bookingService;


    public BookingController(BookingMapper bookingMapper, BookingService bookingService) {
        this.bookingMapper = bookingMapper;
        this.bookingService = bookingService;
    }

    @PostMapping
    public ResponseEntity<CreateBookingResponseDto> createBooking (
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateBookingRequestDto createBookingRequestDto) {
        CreateBookingRequest createBookingRequest = bookingMapper.fromDto(createBookingRequestDto);
        UUID userId = UUID.fromString(jwt.getSubject());
        Booking newBooking = bookingService.createBooking(userId, createBookingRequest);

        return new ResponseEntity<>(bookingMapper.toDto(newBooking), HttpStatus.CREATED);
    }
}
