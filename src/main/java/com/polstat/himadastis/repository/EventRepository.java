// ============================================
// 4. EventRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.Event;
import com.polstat.himadastis.entity.Event.EventStatus;
import com.polstat.himadastis.entity.Event.EventType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByHimadaId(Long himadaId);
    List<Event> findByHimadaIdAndStatus(Long himadaId, EventStatus status);
    List<Event> findByHimadaIdAndType(Long himadaId, EventType type);

    @Query("SELECT e FROM Event e WHERE e.himada.id = :himadaId AND " +
            "e.startDatetime BETWEEN :startDate AND :endDate ORDER BY e.startDatetime")
    List<Event> findEventsByDateRange(@Param("himadaId") Long himadaId,
                                      @Param("startDate") LocalDateTime startDate,
                                      @Param("endDate") LocalDateTime endDate);

    @Query("SELECT e FROM Event e WHERE e.himada.id = :himadaId AND " +
            "e.status = 'PUBLISHED' AND e.startDatetime > :now ORDER BY e.startDatetime")
    List<Event> findUpcomingEvents(@Param("himadaId") Long himadaId,
                                   @Param("now") LocalDateTime now);
}
