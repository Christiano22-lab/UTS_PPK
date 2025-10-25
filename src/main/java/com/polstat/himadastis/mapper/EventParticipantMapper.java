// ============================================
// 5. EventParticipantMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.EventParticipantDto;
import com.polstat.himadastis.entity.EventParticipant;
import com.polstat.himadastis.entity.Event;
import com.polstat.himadastis.entity.Member;

public class EventParticipantMapper {

    public static EventParticipant toEntity(EventParticipantDto dto, Event event, Member member) {
        if (dto == null) return null;

        return EventParticipant.builder()
                .id(dto.getId())
                .event(event)
                .member(member)
                .status(dto.getStatus())
                .registrationDate(dto.getRegistrationDate())
                .attendanceTime(dto.getAttendanceTime())
                .notes(dto.getNotes())
                .build();
    }

    public static EventParticipantDto toDto(EventParticipant entity) {
        if (entity == null) return null;

        return EventParticipantDto.builder()
                .id(entity.getId())
                .eventId(entity.getEvent() != null ? entity.getEvent().getId() : null)
                .memberId(entity.getMember() != null ? entity.getMember().getId() : null)
                .status(entity.getStatus())
                .registrationDate(entity.getRegistrationDate())
                .attendanceTime(entity.getAttendanceTime())
                .notes(entity.getNotes())
                .eventTitle(entity.getEvent() != null ? entity.getEvent().getTitle() : null)
                .memberName(entity.getMember() != null ? entity.getMember().getName() : null)
                .memberNim(entity.getMember() != null ? entity.getMember().getNim() : null)
                .build();
    }
}