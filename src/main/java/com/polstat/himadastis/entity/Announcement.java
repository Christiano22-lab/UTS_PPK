// ============================================
// 6. Announcement.java - Pengumuman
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
@Table(name = "announcements")
public class Announcement {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "himada_id", nullable = false)
    private Himada himada;

    @Column(nullable = false)
    private String title;

    @Column(length = 5000, nullable = false)
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AnnouncementType type; // URGENT, INFO, REMINDER

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AnnouncementStatus status; // DRAFT, PUBLISHED, ARCHIVED

    @Column(name = "priority")
    private Integer priority; // 1-5, 5 adalah tertinggi

    @Column(name = "published_at")
    private LocalDateTime publishedAt;

    @Column(name = "expired_at")
    private LocalDateTime expiredAt;

    @Column(name = "created_by")
    private Long createdBy;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum AnnouncementType {
        URGENT,
        INFO,
        REMINDER,
        GENERAL
    }

    public enum AnnouncementStatus {
        DRAFT,
        PUBLISHED,
        ARCHIVED
    }
}
