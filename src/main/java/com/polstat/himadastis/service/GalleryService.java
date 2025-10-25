// ============================================
// 15. GalleryService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.GalleryDto;
import com.polstat.himadastis.entity.Gallery.MediaType;
import java.util.List;

public interface GalleryService {
    GalleryDto createGallery(GalleryDto galleryDto);
    GalleryDto getGalleryById(Long id);
    List<GalleryDto> getGalleriesByHimada(Long himadaId);
    List<GalleryDto> getGalleriesByEvent(Long eventId);
    List<GalleryDto> getGalleriesByType(Long himadaId, MediaType type);
    GalleryDto updateGallery(Long id, GalleryDto galleryDto);
    void deleteGallery(Long id);
}