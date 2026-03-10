package com.huddleup.Model;

import com.huddleup.Enum.BookingStatus;
import com.huddleup.Model.entities.Room;
import com.huddleup.Model.entities.User;

import java.time.LocalDateTime;

public class CreateBookingRequest {
    private String title;
    private String description;
    private LocalDateTime start;
    private LocalDateTime end;
    private String notes;
    private BookingStatus status;
    private Room room;
}
