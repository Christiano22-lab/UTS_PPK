// ============================================
// 4. EventDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.Event.EventStatus;
import com.polstat.himadastis.entity.Event.EventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventDto {
    private Long id;

    @NotNull(message = "Himada ID tidak boleh kosong")
    private Long himadaId;

    @NotBlank(message = "Judul event tidak boleh kosong")
    private String title;

    private String description;

    @NotNull(message = "Tipe event tidak boleh kosong")
    private EventType type;

    @NotNull(message = "Tanggal mulai tidak boleh kosong")
    private LocalDateTime startDatetime;

    private LocalDateTime endDatetime;
    private String location;
    private String meetingLink;
    private Integer maxParticipants;
    private LocalDateTime registrationDeadline;

    @NotNull(message = "Status tidak boleh kosong")
    private EventStatus status;

    private String bannerUrl;
    private Long createdBy;

    // Informasi tambahan untuk response
    private String himadaName;
    private Integer participantCount;
    private String createdByName;
}