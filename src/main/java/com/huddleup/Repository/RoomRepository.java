package com.huddleup.Repository;

import com.huddleup.Model.Location;
import com.huddleup.Model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Repository
public interface RoomRepository extends JpaRepository<Room, UUID> {

    List<Room> findByLocation(Location location);

    List<Room> findByLocationAndCapacityGreaterThanEqual(Location location, int capacity);

    boolean existsByLocationIdAndName(UUID locationId, String name);

    @Query("""
    SELECT r FROM Room r
    WHERE r.location.id = :locationId
      AND r.capacity >= :capacity
      AND r.active = true
      AND r.id NOT IN (
          SELECT b.room.id FROM Booking b
          WHERE b.startTime < :endTime
            AND b.endTime > :startTime
      )
    """)
    List<Room> findAvailableRooms(
            UUID locationId,
            int capacity,
            Instant startTime,
            Instant endTime
    );

}