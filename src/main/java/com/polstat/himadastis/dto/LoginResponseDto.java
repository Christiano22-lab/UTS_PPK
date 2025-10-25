// ============================================
// 10. LoginResponseDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.User.UserRole;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponseDto {
    private String accessToken;
    private String tokenType = "Bearer";
    private Long userId;
    private String email;
    private String name;
    private UserRole role;
}