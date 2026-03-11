package com.huddleup.Scheduler;

import com.huddleup.Enum.BookingStatus;
import com.huddleup.Enum.RoomStatus;
import com.huddleup.Model.entities.Booking;
import com.huddleup.Model.entities.Room;
import com.huddleup.Repository.BookingRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@EnableScheduling
public class BookingScheduler {
    private final BookingRepository bookingRepository;

    public BookingScheduler(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }


    @Transactional
    @Scheduled(fixedRate = 300000)
    public void completeBookingStatus() {
        log.info("Start scheduled task to change Booking status to complete");
        List<Booking> bookingsToComplete = bookingRepository
                .findAll().stream()
                .filter(booking -> LocalDateTime.now().isAfter(booking.getEnd()) && booking.getStatus() != BookingStatus.COMPLETED)
                .toList();

        for(Booking booking : bookingsToComplete) {
            booking.setStatus(BookingStatus.COMPLETED);

            Room room = booking.getRoom();
            room.setStatus(RoomStatus.AVAILABLE);
        }
    }
}
