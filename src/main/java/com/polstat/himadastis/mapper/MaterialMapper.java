// ============================================
// 7. MaterialMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.MaterialDto;
import com.polstat.himadastis.entity.Material;
import com.polstat.himadastis.entity.Himada;

public class MaterialMapper {

    public static Material toEntity(MaterialDto dto, Himada himada) {
        if (dto == null) return null;

        return Material.builder()
                .id(dto.getId())
                .himada(himada)
                .title(dto.getTitle())
                .description(dto.getDescription())
                .type(dto.getType())
                .category(dto.getCategory())
                .fileUrl(dto.getFileUrl())
                .fileName(dto.getFileName())
                .fileSize(dto.getFileSize())
                .downloadCount(dto.getDownloadCount())
                .uploadedBy(dto.getUploadedBy())
                .build();
    }

    public static MaterialDto toDto(Material entity) {
        if (entity == null) return null;

        return MaterialDto.builder()
                .id(entity.getId())
                .himadaId(entity.getHimada() != null ? entity.getHimada().getId() : null)
                .title(entity.getTitle())
                .description(entity.getDescription())
                .type(entity.getType())
                .category(entity.getCategory())
                .fileUrl(entity.getFileUrl())
                .fileName(entity.getFileName())
                .fileSize(entity.getFileSize())
                .downloadCount(entity.getDownloadCount())
                .uploadedBy(entity.getUploadedBy())
                .createdAt(entity.getCreatedAt())
                .himadaName(entity.getHimada() != null ? entity.getHimada().getName() : null)
                .build();
    }
}
