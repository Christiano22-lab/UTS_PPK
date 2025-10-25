// ============================================
// 6. AnnouncementController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.AnnouncementDto;
import com.polstat.himadastis.service.AnnouncementService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/announcements")
public class AnnouncementController {

    @Autowired
    private AnnouncementService announcementService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<AnnouncementDto>> createAnnouncement(
            @RequestBody @Valid AnnouncementDto announcementDto) {
        try {
            AnnouncementDto created = announcementService.createAnnouncement(announcementDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(created, "Pengumuman berhasil dibuat"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<AnnouncementDto>> getAnnouncementById(@PathVariable Long id) {
        try {
            AnnouncementDto announcement = announcementService.getAnnouncementById(id);
            return ResponseEntity.ok(ApiResponseDto.success(announcement, "Data pengumuman ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/himada/{himadaId}")
    public ResponseEntity<ApiResponseDto<List<AnnouncementDto>>> getAnnouncementsByHimada(
            @PathVariable Long himadaId) {
        List<AnnouncementDto> announcements = announcementService.getAnnouncementsByHimada(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(announcements, "Data pengumuman himada"));
    }

    @GetMapping("/himada/{himadaId}/active")
    public ResponseEntity<ApiResponseDto<List<AnnouncementDto>>> getActiveAnnouncements(
            @PathVariable Long himadaId) {
        List<AnnouncementDto> announcements = announcementService.getActiveAnnouncements(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(announcements, "Pengumuman aktif"));
    }

    @GetMapping("/himada/{himadaId}/urgent")
    public ResponseEntity<ApiResponseDto<List<AnnouncementDto>>> getUrgentAnnouncements(
            @PathVariable Long himadaId) {
        List<AnnouncementDto> announcements = announcementService.getUrgentAnnouncements(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(announcements, "Pengumuman urgent"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<AnnouncementDto>> updateAnnouncement(
            @PathVariable Long id,
            @RequestBody @Valid AnnouncementDto announcementDto) {
        try {
            AnnouncementDto updated = announcementService.updateAnnouncement(id, announcementDto);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Pengumuman berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @PostMapping("/{id}/publish")
    public ResponseEntity<ApiResponseDto<AnnouncementDto>> publishAnnouncement(@PathVariable Long id) {
        try {
            AnnouncementDto published = announcementService.publishAnnouncement(id);
            return ResponseEntity.ok(ApiResponseDto.success(published, "Pengumuman berhasil dipublish"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deleteAnnouncement(@PathVariable Long id) {
        try {
            announcementService.deleteAnnouncement(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Pengumuman berhasil dihapus"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }
}