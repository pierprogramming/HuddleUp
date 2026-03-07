package com.huddleup.Service.impl;

import com.huddleup.Enum.BookingStatus;
import com.huddleup.Model.Booking;
import com.huddleup.Model.Room;
import com.huddleup.Model.User;
import com.huddleup.Repository.BookingRepository;
import com.huddleup.Repository.RoomRepository;
import com.huddleup.Repository.UserRepository;
import com.huddleup.Service.BookingService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public Booking createBooking(
            UUID roomId,
            UUID organizerId,
            String title,
            String description,
            Instant start,
            Instant end,
            Set<UUID> attendeeIds
    ) {

        // Validate time
        if (end.isBefore(start) || end.equals(start)) {
            throw new IllegalArgumentException("Invalid booking time range");
        }

        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new EntityNotFoundException("Room not found"));

        User organizer = userRepository.findById(organizerId)
                .orElseThrow(() -> new EntityNotFoundException("Organizer not found"));

        // 🔒 Conflict check
        boolean existsConflict =
                bookingRepository.existsOverlappingBooking(
                        room,
                        start,
                        end
                );

        if (existsConflict) {
            throw new IllegalStateException("Room is already booked for this time slot");
        }

        // Fetch attendees
        Set<User> attendees = new HashSet<>(
                userRepository.findAllById(attendeeIds)
        );

        Booking booking = Booking.builder()
                .room(room)
                .organizer(organizer)
                .title(title)
                .description(description)
                .startTime(start)
                .endTime(end)
                .attendees(attendees)
                .build();

        return bookingRepository.save(booking);
    }

    @Override
    @Transactional
    public void cancelBooking(UUID bookingId, UUID requesterId) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found"));

        if (!booking.getOrganizer().getId().equals(requesterId)) {
            throw new SecurityException("Only organizer can cancel booking");
        }

        booking.setBookingStatus(BookingStatus.CANCELLED);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Booking> getUserBookings(UUID userId, Pageable pageable) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

        return bookingRepository.findByOrganizer(user, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Booking getDetailedBooking(UUID bookingId) {

        return bookingRepository.findDetailedById(bookingId)
                .orElseThrow(() -> new EntityNotFoundException("Booking not found"));
    }
}