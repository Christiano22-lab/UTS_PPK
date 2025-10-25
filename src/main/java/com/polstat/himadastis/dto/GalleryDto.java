// ============================================
// 8. GalleryDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.Gallery.MediaType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class GalleryDto {
    private Long id;

    @NotNull(message = "Himada ID tidak boleh kosong")
    private Long himadaId;

    private Long eventId;

    @NotBlank(message = "Judul tidak boleh kosong")
    private String title;

    private String description;

    @NotNull(message = "Tipe media tidak boleh kosong")
    private MediaType type;

    @NotBlank(message = "Media URL tidak boleh kosong")
    private String mediaUrl;

    private String thumbnailUrl;
    private Long uploadedBy;
    private LocalDateTime createdAt;

    // Informasi tambahan untuk response
    private String himadaName;
    private String eventTitle;
    private String uploadedByName;
}
