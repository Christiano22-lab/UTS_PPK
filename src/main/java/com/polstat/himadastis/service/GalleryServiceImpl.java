// ============================================
// 16. GalleryServiceImpl.java
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.GalleryDto;
import com.polstat.himadastis.entity.Gallery;
import com.polstat.himadastis.entity.Gallery.MediaType;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.entity.Event;
import com.polstat.himadastis.mapper.GalleryMapper;
import com.polstat.himadastis.repository.GalleryRepository;
import com.polstat.himadastis.repository.HimadaRepository;
import com.polstat.himadastis.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class GalleryServiceImpl implements GalleryService {

    @Autowired
    private GalleryRepository galleryRepository;

    @Autowired
    private HimadaRepository himadaRepository;

    @Autowired
    private EventRepository eventRepository;

    @Override
    @Transactional
    public GalleryDto createGallery(GalleryDto galleryDto) {
        Himada himada = himadaRepository.findById(galleryDto.getHimadaId())
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));

        Event event = null;
        if (galleryDto.getEventId() != null) {
            event = eventRepository.findById(galleryDto.getEventId())
                    .orElse(null);
        }

        Gallery gallery = GalleryMapper.toEntity(galleryDto, himada, event);
        Gallery savedGallery = galleryRepository.save(gallery);
        return GalleryMapper.toDto(savedGallery);
    }

    @Override
    public GalleryDto getGalleryById(Long id) {
        Gallery gallery = galleryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gallery tidak ditemukan"));
        return GalleryMapper.toDto(gallery);
    }

    @Override
    public List<GalleryDto> getGalleriesByHimada(Long himadaId) {
        return galleryRepository.findByHimadaId(himadaId).stream()
                .map(GalleryMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<GalleryDto> getGalleriesByEvent(Long eventId) {
        return galleryRepository.findByEventId(eventId).stream()
                .map(GalleryMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<GalleryDto> getGalleriesByType(Long himadaId, MediaType type) {
        return galleryRepository.findByHimadaIdAndType(himadaId, type).stream()
                .map(GalleryMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public GalleryDto updateGallery(Long id, GalleryDto galleryDto) {
        Gallery gallery = galleryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Gallery tidak ditemukan"));

        gallery.setTitle(galleryDto.getTitle());
        gallery.setDescription(galleryDto.getDescription());
        gallery.setType(galleryDto.getType());
        gallery.setMediaUrl(galleryDto.getMediaUrl());
        gallery.setThumbnailUrl(galleryDto.getThumbnailUrl());

        Gallery updatedGallery = galleryRepository.save(gallery);
        return GalleryMapper.toDto(updatedGallery);
    }

    @Override
    @Transactional
    public void deleteGallery(Long id) {
        if (!galleryRepository.existsById(id)) {
            throw new RuntimeException("Gallery tidak ditemukan");
        }
        galleryRepository.deleteById(id);
    }
}