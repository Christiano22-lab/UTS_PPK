// ============================================
// 6. AnnouncementRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.Announcement;
import com.polstat.himadastis.entity.Announcement.AnnouncementStatus;
import com.polstat.himadastis.entity.Announcement.AnnouncementType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {
    List<Announcement> findByHimadaId(Long himadaId);
    List<Announcement> findByHimadaIdAndStatus(Long himadaId, AnnouncementStatus status);
    List<Announcement> findByHimadaIdAndType(Long himadaId, AnnouncementType type);

    @Query("SELECT a FROM Announcement a WHERE a.himada.id = :himadaId AND " +
            "a.status = 'PUBLISHED' AND (a.expiredAt IS NULL OR a.expiredAt > :now) " +
            "ORDER BY a.priority DESC, a.publishedAt DESC")
    List<Announcement> findActiveAnnouncements(@Param("himadaId") Long himadaId,
                                               @Param("now") LocalDateTime now);

    @Query("SELECT a FROM Announcement a WHERE a.himada.id = :himadaId AND " +
            "a.status = 'PUBLISHED' AND a.type = 'URGENT' AND " +
            "(a.expiredAt IS NULL OR a.expiredAt > :now) " +
            "ORDER BY a.priority DESC")
    List<Announcement> findUrgentAnnouncements(@Param("himadaId") Long himadaId,
                                               @Param("now") LocalDateTime now);
}