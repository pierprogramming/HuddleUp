package com.huddleup.Repository;

import com.huddleup.Model.Booking;
import com.huddleup.Model.Room;
import com.huddleup.Model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {
    List<Booking> findByRoomAndStartTimeBetween(
            Room room,
            Instant start,
            Instant end
    );

    Page<Booking> findByOrganizer(
            User organizer,
            Pageable pageable
    );

    @Query("""
        SELECT CASE WHEN COUNT(b) > 0 THEN true ELSE false END
        FROM Booking b
        WHERE b.room = :room
          AND b.status = 'CONFIRMED'
          AND b.startTime < :endTime
          AND b.endTime > :startTime
    """)
    boolean existsOverlappingBooking(
            Room room,
            Instant startTime,
            Instant endTime
    );

    @EntityGraph(attributePaths = {"attendees", "room", "organizer"})
    Optional<Booking> findDetailedById(UUID id);

    @Query("""
        SELECT b FROM Booking b
        WHERE b.organizer = :user
          AND b.startTime > :now
          AND b.status = 'CONFIRMED'
        ORDER BY b.startTime ASC
    """)
    List<Booking> findUpcomingBookings(User user, Instant now);
}