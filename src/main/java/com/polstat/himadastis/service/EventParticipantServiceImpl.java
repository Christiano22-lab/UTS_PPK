// ============================================
// 10. EventParticipantServiceImpl.java
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.EventParticipantDto;
import com.polstat.himadastis.entity.EventParticipant;
import com.polstat.himadastis.entity.EventParticipant.ParticipantStatus;
import com.polstat.himadastis.entity.Event;
import com.polstat.himadastis.entity.Member;
import com.polstat.himadastis.mapper.EventParticipantMapper;
import com.polstat.himadastis.repository.EventParticipantRepository;
import com.polstat.himadastis.repository.EventRepository;
import com.polstat.himadastis.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EventParticipantServiceImpl implements EventParticipantService {

    @Autowired
    private EventParticipantRepository participantRepository;

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private MemberRepository memberRepository;

    @Override
    @Transactional
    public EventParticipantDto registerParticipant(Long eventId, Long memberId) {
        if (participantRepository.existsByEventIdAndMemberId(eventId, memberId)) {
            throw new RuntimeException("Sudah terdaftar pada event ini");
        }

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event tidak ditemukan"));

        Member member = memberRepository.findById(memberId)
                .orElseThrow(() -> new RuntimeException("Member tidak ditemukan"));

        // Cek kuota peserta
        if (event.getMaxParticipants() != null) {
            Long currentCount = participantRepository.countByEventId(eventId);
            if (currentCount >= event.getMaxParticipants()) {
                throw new RuntimeException("Kuota peserta sudah penuh");
            }
        }

        // Cek deadline registrasi
        if (event.getRegistrationDeadline() != null &&
                LocalDateTime.now().isAfter(event.getRegistrationDeadline())) {
            throw new RuntimeException("Pendaftaran sudah ditutup");
        }

        EventParticipant participant = EventParticipant.builder()
                .event(event)
                .member(member)
                .status(ParticipantStatus.REGISTERED)
                .build();

        EventParticipant savedParticipant = participantRepository.save(participant);
        return EventParticipantMapper.toDto(savedParticipant);
    }

    @Override
    @Transactional
    public EventParticipantDto updateParticipantStatus(Long id, ParticipantStatus status) {
        EventParticipant participant = participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant tidak ditemukan"));

        participant.setStatus(status);
        if (status == ParticipantStatus.ATTENDED) {
            participant.setAttendanceTime(LocalDateTime.now());
        }

        EventParticipant updatedParticipant = participantRepository.save(participant);
        return EventParticipantMapper.toDto(updatedParticipant);
    }

    @Override
    public List<EventParticipantDto> getParticipantsByEvent(Long eventId) {
        return participantRepository.findByEventId(eventId).stream()
                .map(EventParticipantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<EventParticipantDto> getEventsByMember(Long memberId) {
        return participantRepository.findByMemberId(memberId).stream()
                .map(EventParticipantMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void cancelParticipation(Long id) {
        EventParticipant participant = participantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Participant tidak ditemukan"));

        participant.setStatus(ParticipantStatus.CANCELLED);
        participantRepository.save(participant);
    }

    @Override
    public boolean isAlreadyRegistered(Long eventId, Long memberId) {
        return participantRepository.existsByEventIdAndMemberId(eventId, memberId);
    }
}