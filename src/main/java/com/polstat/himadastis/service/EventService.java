// ============================================
// 7. EventService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.EventDto;
import com.polstat.himadastis.entity.Event.EventStatus;
import com.polstat.himadastis.entity.Event.EventType;
import java.time.LocalDateTime;
import java.util.List;

public interface EventService {
    EventDto createEvent(EventDto eventDto);
    EventDto getEventById(Long id);
    List<EventDto> getEventsByHimada(Long himadaId);
    List<EventDto> getEventsByHimadaAndStatus(Long himadaId, EventStatus status);
    List<EventDto> getEventsByHimadaAndType(Long himadaId, EventType type);
    List<EventDto> getUpcomingEvents(Long himadaId);
    EventDto updateEvent(Long id, EventDto eventDto);
    void deleteEvent(Long id);
}