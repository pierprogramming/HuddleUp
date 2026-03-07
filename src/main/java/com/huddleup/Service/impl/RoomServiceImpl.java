package com.huddleup.Service.impl;

import com.huddleup.Model.Room;
import com.huddleup.Repository.RoomRepository;
import com.huddleup.Service.RoomService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class RoomServiceImpl implements RoomService {

    private final RoomRepository roomRepository;

    @Override
    public Room getById(UUID id) {
        return roomRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Room not found"));
    }

    @Override
    public List<Room> findAvailableRooms(
            UUID locationId,
            int capacity,
            Instant start,
            Instant end) {

        if (end.isBefore(start) || end.equals(start)) {
            throw new IllegalArgumentException("Invalid time range");
        }

        return roomRepository.findAvailableRooms(
                locationId,
                capacity,
                start,
                end
        );
    }
}