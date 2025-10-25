// ============================================
// 1. UserMapper.java
// ============================================
package com.polstat.himadastis.mapper;

import com.polstat.himadastis.dto.UserDto;
import com.polstat.himadastis.entity.User;

public class UserMapper {

    public static User toEntity(UserDto dto) {
        if (dto == null) return null;

        return User.builder()
                .id(dto.getId())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .name(dto.getName())
                .role(dto.getRole())
                .build();
    }

    public static UserDto toDto(User entity) {
        if (entity == null) return null;

        return UserDto.builder()
                .id(entity.getId())
                .email(entity.getEmail())
                .password(entity.getPassword())
                .name(entity.getName())
                .role(entity.getRole())
                .build();
    }
}