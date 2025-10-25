// ============================================
// 3. MemberMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.MemberDto;
import com.polstat.himadastis.entity.Member;
import com.polstat.himadastis.entity.User;
import com.polstat.himadastis.entity.Himada;

public class MemberMapper {

    public static Member toEntity(MemberDto dto, User user, Himada himada) {
        if (dto == null) return null;

        return Member.builder()
                .id(dto.getId())
                .user(user)
                .himada(himada)
                .nim(dto.getNim())
                .name(dto.getName())
                .generation(dto.getGeneration())
                .major(dto.getMajor())
                .phoneNumber(dto.getPhoneNumber())
                .address(dto.getAddress())
                .joinDate(dto.getJoinDate())
                .status(dto.getStatus())
                .position(dto.getPosition())
                .profilePictureUrl(dto.getProfilePictureUrl())
                .build();
    }

    public static MemberDto toDto(Member entity) {
        if (entity == null) return null;

        return MemberDto.builder()
                .id(entity.getId())
                .userId(entity.getUser() != null ? entity.getUser().getId() : null)
                .himadaId(entity.getHimada() != null ? entity.getHimada().getId() : null)
                .nim(entity.getNim())
                .name(entity.getName())
                .generation(entity.getGeneration())
                .major(entity.getMajor())
                .phoneNumber(entity.getPhoneNumber())
                .address(entity.getAddress())
                .joinDate(entity.getJoinDate())
                .status(entity.getStatus())
                .position(entity.getPosition())
                .profilePictureUrl(entity.getProfilePictureUrl())
                .himadaName(entity.getHimada() != null ? entity.getHimada().getName() : null)
                .userEmail(entity.getUser() != null ? entity.getUser().getEmail() : null)
                .build();
    }
}