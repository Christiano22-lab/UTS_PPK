// ============================================
// 4. Event.java - Entity untuk Kegiatan
// ============================================
package com.polstat.himadastis.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "events")
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "himada_id", nullable = false)
    private Himada himada;

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventType type; // RAPAT, ACARA, MUDIK_BARENG, LAINNYA

    @Column(name = "start_datetime", nullable = false)
    private LocalDateTime startDatetime;

    @Column(name = "end_datetime")
    private LocalDateTime endDatetime;

    @Column(length = 500)
    private String location;

    @Column(name = "meeting_link")
    private String meetingLink; // Link zoom/gmeet untuk rapat online

    @Column(name = "max_participants")
    private Integer maxParticipants;

    @Column(name = "registration_deadline")
    private LocalDateTime registrationDeadline;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private EventStatus status; // DRAFT, PUBLISHED, ONGOING, COMPLETED, CANCELLED

    @Column(name = "banner_url")
    private String bannerUrl;

    @Column(name = "created_by")
    private Long createdBy; // User ID yang membuat

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "event", cascade = CascadeType.ALL)
    private List<EventParticipant> participants;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum EventType {
        RAPAT,
        ACARA_KEBERSAMAAN,
        MUDIK_BARENG,
        PELATIHAN,
        SEMINAR,
        LAINNYA
    }

    public enum EventStatus {
        DRAFT,
        PUBLISHED,
        ONGOING,
        COMPLETED,
        CANCELLED
    }
}