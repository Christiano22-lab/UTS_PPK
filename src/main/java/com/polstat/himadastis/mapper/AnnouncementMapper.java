// ============================================
// 6. AnnouncementMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.AnnouncementDto;
import com.polstat.himadastis.entity.Announcement;
import com.polstat.himadastis.entity.Himada;

public class AnnouncementMapper {

    public static Announcement toEntity(AnnouncementDto dto, Himada himada) {
        if (dto == null) return null;

        return Announcement.builder()
                .id(dto.getId())
                .himada(himada)
                .title(dto.getTitle())
                .content(dto.getContent())
                .type(dto.getType())
                .status(dto.getStatus())
                .priority(dto.getPriority())
                .publishedAt(dto.getPublishedAt())
                .expiredAt(dto.getExpiredAt())
                .createdBy(dto.getCreatedBy())
                .build();
    }

    public static AnnouncementDto toDto(Announcement entity) {
        if (entity == null) return null;

        return AnnouncementDto.builder()
                .id(entity.getId())
                .himadaId(entity.getHimada() != null ? entity.getHimada().getId() : null)
                .title(entity.getTitle())
                .content(entity.getContent())
                .type(entity.getType())
                .status(entity.getStatus())
                .priority(entity.getPriority())
                .publishedAt(entity.getPublishedAt())
                .expiredAt(entity.getExpiredAt())
                .createdBy(entity.getCreatedBy())
                .himadaName(entity.getHimada() != null ? entity.getHimada().getName() : null)
                .build();
    }
}