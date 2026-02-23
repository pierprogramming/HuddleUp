package com.huddleup.Model;

import com.huddleup.Enum.RoomStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.UuidGenerator;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {

    @Id
    @GeneratedValue
    @UuidGenerator
    private UUID id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "location_id", nullable = false)
    private Location location;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private int capacity;

    private boolean hasProjector;
    private boolean hasWhiteboard;
    private boolean hasVideoConference;

    private String floor;

    private RoomStatus active = RoomStatus.UNAVAILABLE;

    @OneToMany(mappedBy = "room")
    private List<Booking> bookings = new ArrayList<>();
}
