// ============================================
// 4. EventController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.EventDto;
import com.polstat.himadastis.entity.Event.EventStatus;
import com.polstat.himadastis.entity.Event.EventType;
import com.polstat.himadastis.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<EventDto>> createEvent(@RequestBody @Valid EventDto eventDto) {
        try {
            EventDto created = eventService.createEvent(eventDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(created, "Event berhasil dibuat"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<EventDto>> getEventById(@PathVariable Long id) {
        try {
            EventDto event = eventService.getEventById(id);
            return ResponseEntity.ok(ApiResponseDto.success(event, "Data event ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/himada/{himadaId}")
    public ResponseEntity<ApiResponseDto<List<EventDto>>> getEventsByHimada(@PathVariable Long himadaId) {
        List<EventDto> events = eventService.getEventsByHimada(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(events, "Data event himada"));
    }

    @GetMapping("/himada/{himadaId}/status/{status}")
    public ResponseEntity<ApiResponseDto<List<EventDto>>> getEventsByHimadaAndStatus(
            @PathVariable Long himadaId,
            @PathVariable EventStatus status) {
        List<EventDto> events = eventService.getEventsByHimadaAndStatus(himadaId, status);
        return ResponseEntity.ok(ApiResponseDto.success(events, "Data event berdasarkan status"));
    }

    @GetMapping("/himada/{himadaId}/type/{type}")
    public ResponseEntity<ApiResponseDto<List<EventDto>>> getEventsByHimadaAndType(
            @PathVariable Long himadaId,
            @PathVariable EventType type) {
        List<EventDto> events = eventService.getEventsByHimadaAndType(himadaId, type);
        return ResponseEntity.ok(ApiResponseDto.success(events, "Data event berdasarkan tipe"));
    }

    @GetMapping("/himada/{himadaId}/upcoming")
    public ResponseEntity<ApiResponseDto<List<EventDto>>> getUpcomingEvents(@PathVariable Long himadaId) {
        List<EventDto> events = eventService.getUpcomingEvents(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(events, "Data event mendatang"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<EventDto>> updateEvent(
            @PathVariable Long id,
            @RequestBody @Valid EventDto eventDto) {
        try {
            EventDto updated = eventService.updateEvent(id, eventDto);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Event berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deleteEvent(@PathVariable Long id) {
        try {
            eventService.deleteEvent(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Event berhasil dihapus"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }
}