package com.huddleup.Service;

import com.huddleup.Model.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public interface BookingService {

    Booking createBooking(
            UUID roomId,
            UUID organizerId,
            String title,
            String description,
            Instant start,
            Instant end,
            Set<UUID> attendeeIds
    );

    void cancelBooking(UUID bookingId, UUID requesterId);

    Page<Booking> getUserBookings(UUID userId, Pageable pageable);

    Booking getDetailedBooking(UUID bookingId);
}