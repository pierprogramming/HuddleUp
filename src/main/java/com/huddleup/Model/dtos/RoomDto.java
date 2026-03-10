package com.huddleup.Model.dtos;

import com.huddleup.Enum.RoomSize;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RoomDto {
    private UUID roomId;
    private String roomNumber;
    private RoomSize size;

    private boolean hasProjector;
    private boolean hasWhiteboard;
    private boolean hasVideoConference;
}
