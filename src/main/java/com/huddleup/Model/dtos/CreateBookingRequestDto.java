package com.huddleup.Model.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookingRequestDto {
    @NotBlank(message = "Title of the meeting is required.")
    private String title;
    private String description;

    @NotNull(message = "Start Date and Time is required.")
    private LocalDateTime start;

    @NotNull(message = "End Date and Time is required.")
    private LocalDateTime end;

    @NotNull
    private UUID roomId;
    private String notes;

    @NotEmpty
    private List<String> attendees = new ArrayList<>();
}
