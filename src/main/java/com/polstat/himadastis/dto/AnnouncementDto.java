// ============================================
// 6. AnnouncementDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.Announcement.AnnouncementStatus;
import com.polstat.himadastis.entity.Announcement.AnnouncementType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AnnouncementDto {
    private Long id;

    @NotNull(message = "Himada ID tidak boleh kosong")
    private Long himadaId;

    @NotBlank(message = "Judul tidak boleh kosong")
    private String title;

    @NotBlank(message = "Konten tidak boleh kosong")
    private String content;

    @NotNull(message = "Tipe tidak boleh kosong")
    private AnnouncementType type;

    @NotNull(message = "Status tidak boleh kosong")
    private AnnouncementStatus status;

    private Integer priority;
    private LocalDateTime publishedAt;
    private LocalDateTime expiredAt;
    private Long createdBy;

    // Informasi tambahan untuk response
    private String himadaName;
    private String createdByName;
}