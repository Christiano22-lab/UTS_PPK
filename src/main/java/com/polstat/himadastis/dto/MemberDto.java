// ============================================
// 3. MemberDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.Member.MemberPosition;
import com.polstat.himadastis.entity.Member.MemberStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MemberDto {
    private Long id;

    @NotNull(message = "User ID tidak boleh kosong")
    private Long userId;

    @NotNull(message = "Himada ID tidak boleh kosong")
    private Long himadaId;

    @NotBlank(message = "NIM tidak boleh kosong")
    private String nim;

    @NotBlank(message = "Nama tidak boleh kosong")
    private String name;

    private Integer generation;
    private String major;
    private String phoneNumber;
    private String address;
    private LocalDate joinDate;

    @NotNull(message = "Status tidak boleh kosong")
    private MemberStatus status;

    private MemberPosition position;
    private String profilePictureUrl;

    // Informasi tambahan untuk response
    private String himadaName;
    private String userEmail;
}