// ============================================
// 5. EventParticipantRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.EventParticipant;
import com.polstat.himadastis.entity.EventParticipant.ParticipantStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface EventParticipantRepository extends JpaRepository<EventParticipant, Long> {
    List<EventParticipant> findByEventId(Long eventId);
    List<EventParticipant> findByMemberId(Long memberId);
    List<EventParticipant> findByEventIdAndStatus(Long eventId, ParticipantStatus status);
    Optional<EventParticipant> findByEventIdAndMemberId(Long eventId, Long memberId);
    Boolean existsByEventIdAndMemberId(Long eventId, Long memberId);

    @Query("SELECT COUNT(ep) FROM EventParticipant ep WHERE ep.event.id = :eventId")
    Long countByEventId(@Param("eventId") Long eventId);

    @Query("SELECT COUNT(ep) FROM EventParticipant ep WHERE ep.event.id = :eventId AND ep.status = :status")
    Long countByEventIdAndStatus(@Param("eventId") Long eventId,
                                 @Param("status") ParticipantStatus status);
}