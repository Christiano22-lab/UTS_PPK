// ============================================
// 5. EventParticipant.java - Peserta Event
// ============================================
package com.polstat.himadastis.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "event_participants")
public class EventParticipant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @ManyToOne
    @JoinColumn(name = "member_id", nullable = false)
    private Member member;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ParticipantStatus status; // REGISTERED, ATTENDED, ABSENT

    @Column(name = "registration_date")
    private LocalDateTime registrationDate;

    @Column(name = "attendance_time")
    private LocalDateTime attendanceTime;

    @Column(length = 500)
    private String notes;

    @PrePersist
    protected void onCreate() {
        registrationDate = LocalDateTime.now();
    }

    public enum ParticipantStatus {
        REGISTERED,
        ATTENDED,
        ABSENT,
        CANCELLED
    }
}