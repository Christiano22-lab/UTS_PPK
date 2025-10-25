// ============================================
// 2. HimadaMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.HimadaDto;
import com.polstat.himadastis.entity.Himada;

public class HimadaMapper {

    public static Himada toEntity(HimadaDto dto) {
        if (dto == null) return null;

        return Himada.builder()
                .id(dto.getId())
                .code(dto.getCode())
                .name(dto.getName())
                .description(dto.getDescription())
                .province(dto.getProvince())
                .logoUrl(dto.getLogoUrl())
                .contactPhone(dto.getContactPhone())
                .contactEmail(dto.getContactEmail())
                .isActive(dto.getIsActive())
                .build();
    }

    public static HimadaDto toDto(Himada entity) {
        if (entity == null) return null;

        return HimadaDto.builder()
                .id(entity.getId())
                .code(entity.getCode())
                .name(entity.getName())
                .description(entity.getDescription())
                .province(entity.getProvince())
                .logoUrl(entity.getLogoUrl())
                .contactPhone(entity.getContactPhone())
                .contactEmail(entity.getContactEmail())
                .isActive(entity.getIsActive())
                .build();
    }
}
