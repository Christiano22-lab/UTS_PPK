// ============================================
// 2. HimadaDto.java
// ============================================
package com.polstat.himadastis.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class HimadaDto {
    private Long id;

    @NotBlank(message = "Kode himada tidak boleh kosong")
    private String code;

    @NotBlank(message = "Nama himada tidak boleh kosong")
    private String name;

    private String description;
    private String province;
    private String logoUrl;
    private String contactPhone;
    private String contactEmail;
    private Boolean isActive;
}