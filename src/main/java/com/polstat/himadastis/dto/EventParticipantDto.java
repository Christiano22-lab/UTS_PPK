// ============================================
// 5. EventParticipantDto.java
// ============================================
package com.polstat.himadastis.dto;

import com.polstat.himadastis.entity.EventParticipant.ParticipantStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EventParticipantDto {
    private Long id;

    @NotNull(message = "Event ID tidak boleh kosong")
    private Long eventId;

    @NotNull(message = "Member ID tidak boleh kosong")
    private Long memberId;

    @NotNull(message = "Status tidak boleh kosong")
    private ParticipantStatus status;

    private LocalDateTime registrationDate;
    private LocalDateTime attendanceTime;
    private String notes;

    // Informasi tambahan untuk response
    private String eventTitle;
    private String memberName;
    private String memberNim;
}