package com.huddleup.Model;

import com.huddleup.Enum.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookingRequest {
    private String title;
    private String description;
    private LocalDateTime start;
    private LocalDateTime end;
    private String notes;
    private List<String> attendeeEmails = new ArrayList<>();
}
