// ============================================
// 4. EventMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.EventDto;
import com.polstat.himadastis.entity.Event;
import com.polstat.himadastis.entity.Himada;

public class EventMapper {

    public static Event toEntity(EventDto dto, Himada himada) {
        if (dto == null) return null;

        return Event.builder()
                .id(dto.getId())
                .himada(himada)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .type(dto.getType())
                .startDatetime(dto.getStartDatetime())
                .endDatetime(dto.getEndDatetime())
                .location(dto.getLocation())
                .meetingLink(dto.getMeetingLink())
                .maxParticipants(dto.getMaxParticipants())
                .registrationDeadline(dto.getRegistrationDeadline())
                .status(dto.getStatus())
                .bannerUrl(dto.getBannerUrl())
                .createdBy(dto.getCreatedBy())
                .build();
    }

    public static EventDto toDto(Event entity) {
        if (entity == null) return null;

        return EventDto.builder()
                .id(entity.getId())
                .himadaId(entity.getHimada() != null ? entity.getHimada().getId() : null)
                .title(entity.getTitle())
                .description(entity.getDescription())
                .type(entity.getType())
                .startDatetime(entity.getStartDatetime())
                .endDatetime(entity.getEndDatetime())
                .location(entity.getLocation())
                .meetingLink(entity.getMeetingLink())
                .maxParticipants(entity.getMaxParticipants())
                .registrationDeadline(entity.getRegistrationDeadline())
                .status(entity.getStatus())
                .bannerUrl(entity.getBannerUrl())
                .createdBy(entity.getCreatedBy())
                .himadaName(entity.getHimada() != null ? entity.getHimada().getName() : null)
                .build();
    }
}