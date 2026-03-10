package com.huddleup.Model.entities;

import com.huddleup.Enum.RoomSize;
import com.huddleup.Enum.RoomStatus;
import jakarta.persistence.*;
import lombok.*;

import java.util.UUID;

@Entity
@Table(name = "Rooms")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Room {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "number", nullable = false)
    private String roomNumber;

    @Column(name = "size", nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomSize size;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private RoomStatus status;

    @Column(name = "hasProjector")
    private boolean hasProjector;

    @Column(name = "hasWhiteboard")
    private boolean hasWhiteboard;

    @Column(name = "hasVideoConference")
    private boolean hasVideoConference;


}
