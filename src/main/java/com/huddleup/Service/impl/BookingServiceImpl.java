package com.huddleup.Service.impl;

import com.huddleup.Enum.BookingStatus;
import com.huddleup.Enum.RoomStatus;
import com.huddleup.Exceptions.RoomIsUnavailable;
import com.huddleup.Exceptions.RoomNotFoundException;
import com.huddleup.Exceptions.UserNotFoundException;
import com.huddleup.Model.CreateBookingRequest;
import com.huddleup.Model.entities.Booking;
import com.huddleup.Model.entities.Room;
import com.huddleup.Model.entities.User;
import com.huddleup.Repository.BookingRepository;
import com.huddleup.Repository.RoomRepository;
import com.huddleup.Repository.UserRepository;
import com.huddleup.Service.BookingService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
public class BookingServiceImpl implements BookingService {
    private final UserRepository userRepository;
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public BookingServiceImpl(UserRepository userRepository, RoomRepository roomRepository, BookingRepository bookingRepository) {
        this.userRepository = userRepository;
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    @Override
    public Booking createBooking(UUID organizerId, CreateBookingRequest booking) {
        User organizer = userRepository.findById(organizerId).orElseThrow(() -> new UserNotFoundException(
                String.format("user with Id '%s' not found", organizerId)
        ));

        Room room = roomRepository.findById(booking.getRoomId()).orElseThrow(() -> new RoomNotFoundException(
                String.format("room with Id '%s' not found", booking.getRoomId())
        ));

        if(room.getStatus() != RoomStatus.AVAILABLE) {
            throw new RoomIsUnavailable();
        }

        List<User> attendees = userRepository.findByEmailIn(booking.getAttendees());

        Booking newBooking = Booking.builder()
                .start(booking.getStart())
                .end(booking.getEnd())
                .title(booking.getTitle())
                .description(booking.getDescription())
                .notes(booking.getNotes())
                .status(BookingStatus.CONFIRMED)
                .room(room)
                .organizer(organizer)
                .attendees(new HashSet<>(attendees))
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        room.setStatus(RoomStatus.BOOKED);

        return bookingRepository.save(newBooking);
    }
}