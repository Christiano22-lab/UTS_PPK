// ============================================
// 8. GalleryController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.GalleryDto;
import com.polstat.himadastis.entity.Gallery.MediaType;
import com.polstat.himadastis.service.GalleryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/galleries")
public class GalleryController {

    @Autowired
    private GalleryService galleryService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<GalleryDto>> createGallery(
            @RequestBody @Valid GalleryDto galleryDto) {
        try {
            GalleryDto created = galleryService.createGallery(galleryDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(created, "Media berhasil diupload"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<GalleryDto>> getGalleryById(@PathVariable Long id) {
        try {
            GalleryDto gallery = galleryService.getGalleryById(id);
            return ResponseEntity.ok(ApiResponseDto.success(gallery, "Data gallery ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/himada/{himadaId}")
    public ResponseEntity<ApiResponseDto<List<GalleryDto>>> getGalleriesByHimada(
            @PathVariable Long himadaId) {
        List<GalleryDto> galleries = galleryService.getGalleriesByHimada(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(galleries, "Data gallery himada"));
    }

    @GetMapping("/event/{eventId}")
    public ResponseEntity<ApiResponseDto<List<GalleryDto>>> getGalleriesByEvent(
            @PathVariable Long eventId) {
        List<GalleryDto> galleries = galleryService.getGalleriesByEvent(eventId);
        return ResponseEntity.ok(ApiResponseDto.success(galleries, "Data gallery event"));
    }

    @GetMapping("/himada/{himadaId}/type/{type}")
    public ResponseEntity<ApiResponseDto<List<GalleryDto>>> getGalleriesByType(
            @PathVariable Long himadaId,
            @PathVariable MediaType type) {
        List<GalleryDto> galleries = galleryService.getGalleriesByType(himadaId, type);
        return ResponseEntity.ok(ApiResponseDto.success(galleries, "Data gallery berdasarkan tipe"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<GalleryDto>> updateGallery(
            @PathVariable Long id,
            @RequestBody @Valid GalleryDto galleryDto) {
        try {
            GalleryDto updated = galleryService.updateGallery(id, galleryDto);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Gallery berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deleteGallery(@PathVariable Long id) {
        try {
            galleryService.deleteGallery(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Gallery berhasil dihapus"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }
}