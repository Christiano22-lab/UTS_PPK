// ============================================
// 8. GalleryMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.GalleryDto;
import com.polstat.himadastis.entity.Gallery;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.entity.Event;

public class GalleryMapper {

    public static Gallery toEntity(GalleryDto dto, Himada himada, Event event) {
        if (dto == null) return null;

        return Gallery.builder()
                .id(dto.getId())
                .himada(himada)
                .event(event)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .type(dto.getType())
                .mediaUrl(dto.getMediaUrl())
                .thumbnailUrl(dto.getThumbnailUrl())
                .uploadedBy(dto.getUploadedBy())
                .build();
    }

    public static GalleryDto toDto(Gallery entity) {
        if (entity == null) return null;

        return GalleryDto.builder()
                .id(entity.getId())
                .himadaId(entity.getHimada() != null ? entity.getHimada().getId() : null)
                .eventId(entity.getEvent() != null ? entity.getEvent().getId() : null)
                .title(entity.getTitle())
                .description(entity.getDescription())
                .type(entity.getType())
                .mediaUrl(entity.getMediaUrl())
                .thumbnailUrl(entity.getThumbnailUrl())
                .uploadedBy(entity.getUploadedBy())
                .createdAt(entity.getCreatedAt())
                .himadaName(entity.getHimada() != null ? entity.getHimada().getName() : null)
                .eventTitle(entity.getEvent() != null ? entity.getEvent().getTitle() : null)
                .build();
    }
}