// ============================================
// 8. EventServiceImpl.java (Implementation)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.EventDto;
import com.polstat.himadastis.entity.Event;
import com.polstat.himadastis.entity.Event.EventStatus;
import com.polstat.himadastis.entity.Event.EventType;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.mapper.EventMapper;
import com.polstat.himadastis.repository.EventRepository;
import com.polstat.himadastis.repository.HimadaRepository;
import com.polstat.himadastis.repository.EventParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventServiceImpl implements EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private HimadaRepository himadaRepository;

    @Autowired
    private EventParticipantRepository participantRepository;

    @Override
    @Transactional
    public EventDto createEvent(EventDto eventDto) {
        Himada himada = himadaRepository.findById(eventDto.getHimadaId())
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));

        Event event = EventMapper.toEntity(eventDto, himada);
        Event savedEvent = eventRepository.save(event);

        EventDto result = EventMapper.toDto(savedEvent);
        result.setParticipantCount(0);
        return result;
    }

    @Override
    public EventDto getEventById(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event tidak ditemukan"));

        EventDto eventDto = EventMapper.toDto(event);
        Long participantCount = participantRepository.countByEventId(id);
        eventDto.setParticipantCount(participantCount.intValue());

        return eventDto;
    }

    @Override
    public List<EventDto> getEventsByHimada(Long himadaId) {
        return eventRepository.findByHimadaId(himadaId).stream()
                .map(event -> {
                    EventDto dto = EventMapper.toDto(event);
                    Long count = participantRepository.countByEventId(event.getId());
                    dto.setParticipantCount(count.intValue());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getEventsByHimadaAndStatus(Long himadaId, EventStatus status) {
        return eventRepository.findByHimadaIdAndStatus(himadaId, status).stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getEventsByHimadaAndType(Long himadaId, EventType type) {
        return eventRepository.findByHimadaIdAndType(himadaId, type).stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventDto> getUpcomingEvents(Long himadaId) {
        return eventRepository.findUpcomingEvents(himadaId, LocalDateTime.now()).stream()
                .map(EventMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public EventDto updateEvent(Long id, EventDto eventDto) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event tidak ditemukan"));

        event.setTitle(eventDto.getTitle());
        event.setDescription(eventDto.getDescription());
        event.setType(eventDto.getType());
        event.setStartDatetime(eventDto.getStartDatetime());
        event.setEndDatetime(eventDto.getEndDatetime());
        event.setLocation(eventDto.getLocation());
        event.setMeetingLink(eventDto.getMeetingLink());
        event.setMaxParticipants(eventDto.getMaxParticipants());
        event.setRegistrationDeadline(eventDto.getRegistrationDeadline());
        event.setStatus(eventDto.getStatus());
        event.setBannerUrl(eventDto.getBannerUrl());

        Event updatedEvent = eventRepository.save(event);
        return EventMapper.toDto(updatedEvent);
    }

    @Override
    @Transactional
    public void deleteEvent(Long id) {
        if (!eventRepository.existsById(id)) {
            throw new RuntimeException("Event tidak ditemukan");
        }
        eventRepository.deleteById(id);
    }
}