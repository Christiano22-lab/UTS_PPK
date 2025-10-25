// ============================================
// 9. EventParticipantService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.EventParticipantDto;
import com.polstat.himadastis.entity.EventParticipant.ParticipantStatus;
import java.util.List;

public interface EventParticipantService {
    EventParticipantDto registerParticipant(Long eventId, Long memberId);
    EventParticipantDto updateParticipantStatus(Long id, ParticipantStatus status);
    List<EventParticipantDto> getParticipantsByEvent(Long eventId);
    List<EventParticipantDto> getEventsByMember(Long memberId);
    void cancelParticipation(Long id);
    boolean isAlreadyRegistered(Long eventId, Long memberId);
}