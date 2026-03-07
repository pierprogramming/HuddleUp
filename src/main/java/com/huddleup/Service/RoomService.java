package com.huddleup.Service;

import com.huddleup.Model.Room;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

public interface RoomService {
    Room getById(UUID id);

    List<Room> findAvailableRooms(
            UUID locationId,
            int capacity,
            Instant start,
            Instant end);
}
