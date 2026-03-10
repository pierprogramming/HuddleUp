package com.huddleup.Model.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookingResponseDto {
    private String title;
    private String description;
    private LocalDateTime start;
    private LocalDateTime end;
    private String notes;

    private UserDto organizer;
    private RoomDto room;

    @NotEmpty
    private Set<UserDto> attendees = new HashSet<>();
}
