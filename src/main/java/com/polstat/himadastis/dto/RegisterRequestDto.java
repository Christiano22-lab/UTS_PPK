// ============================================
// 11. RegisterRequestDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.User.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequestDto {
    @NotBlank(message = "Email tidak boleh kosong")
    @Email(message = "Format email tidak valid")
    private String email;

    @NotBlank(message = "Password tidak boleh kosong")
    private String password;

    @NotBlank(message = "Nama tidak boleh kosong")
    private String name;

    @NotNull(message = "Role tidak boleh kosong")
    private UserRole role;
}