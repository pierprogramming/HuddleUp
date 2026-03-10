package com.huddleup.Service;

import com.huddleup.Model.CreateBookingRequest;
import com.huddleup.Model.entities.Booking;

import java.util.UUID;

public interface BookingService {
    Booking createBooking(UUID organizerId, UUID roomId, CreateBookingRequest booking);
}