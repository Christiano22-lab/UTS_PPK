// ============================================
// 7. MaterialDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.Material.MaterialType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class MaterialDto {
    private Long id;

    @NotNull(message = "Himada ID tidak boleh kosong")
    private Long himadaId;

    @NotBlank(message = "Judul tidak boleh kosong")
    private String title;

    private String description;

    @NotNull(message = "Tipe material tidak boleh kosong")
    private MaterialType type;

    private String category;

    @NotBlank(message = "File URL tidak boleh kosong")
    private String fileUrl;

    private String fileName;
    private Long fileSize;
    private Integer downloadCount;
    private Long uploadedBy;
    private LocalDateTime createdAt;

    // Informasi tambahan untuk response
    private String himadaName;
    private String uploadedByName;
}