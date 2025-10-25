// ============================================
// 5. EventParticipantController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.EventParticipantDto;
import com.polstat.himadastis.entity.EventParticipant.ParticipantStatus;
import com.polstat.himadastis.service.EventParticipantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/event-participants")
public class EventParticipantController {

    @Autowired
    private EventParticipantService participantService;

    @PostMapping("/register")
    public ResponseEntity<ApiResponseDto<EventParticipantDto>> registerParticipant(
            @RequestParam Long eventId,
            @RequestParam Long memberId) {
        try {
            EventParticipantDto participant = participantService.registerParticipant(eventId, memberId);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(participant, "Berhasil mendaftar event"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<ApiResponseDto<EventParticipantDto>> updateParticipantStatus(
            @PathVariable Long id,
            @RequestParam ParticipantStatus status) {
        try {
            EventParticipantDto updated = participantService.updateParticipantStatus(id, status);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Status berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<ApiResponseDto<List<EventParticipantDto>>> getParticipantsByEvent(
            @PathVariable Long eventId) {
        List<EventParticipantDto> participants = participantService.getParticipantsByEvent(eventId);
        return ResponseEntity.ok(ApiResponseDto.success(participants, "Daftar peserta event"));
    }

    @GetMapping("/member/{memberId}")
    public ResponseEntity<ApiResponseDto<List<EventParticipantDto>>> getEventsByMember(
            @PathVariable Long memberId) {
        List<EventParticipantDto> events = participantService.getEventsByMember(memberId);
        return ResponseEntity.ok(ApiResponseDto.success(events, "Daftar event yang diikuti"));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponseDto<Void>> cancelParticipation(@PathVariable Long id) {
        try {
            participantService.cancelParticipation(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Pendaftaran berhasil dibatalkan"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/check")
    public ResponseEntity<ApiResponseDto<Boolean>> checkRegistration(
            @RequestParam Long eventId,
            @RequestParam Long memberId) {
        boolean isRegistered = participantService.isAlreadyRegistered(eventId, memberId);
        return ResponseEntity.ok(ApiResponseDto.success(isRegistered,
                isRegistered ? "Sudah terdaftar" : "Belum terdaftar"));
    }
}