// ============================================
// 3. Member.java - Entity untuk Anggota
// ============================================
package com.polstat.himadastis.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "members")
public class Member {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "himada_id", nullable = false)
    private Himada himada;

    @Column(nullable = false, unique = true)
    private String nim; // NIM mahasiswa

    @Column(nullable = false)
    private String name;

    @Column(name = "generation") // Angkatan
    private Integer generation;

    @Column(name = "major") // Jurusan
    private String major;

    @Column(name = "phone_number")
    private String phoneNumber;

    @Column(name = "address", length = 500)
    private String address;

    @Column(name = "join_date")
    private LocalDate joinDate;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MemberStatus status; // ACTIVE, ALUMNI, INACTIVE

    @Enumerated(EnumType.STRING)
    @Column(name = "position")
    private MemberPosition position; // KETUA, WAKIL, SEKRETARIS, dll

    @Column(name = "profile_picture_url")
    private String profilePictureUrl;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
        if (joinDate == null) {
            joinDate = LocalDate.now();
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

    public enum MemberStatus {
        ACTIVE,
        ALUMNI,
        INACTIVE
    }

    public enum MemberPosition {
        KETUA,
        WAKIL_KETUA,
        SEKRETARIS,
        BENDAHARA,
        KOORDINATOR,
        ANGGOTA
    }
}