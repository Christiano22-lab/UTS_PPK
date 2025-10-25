// ============================================
// 12. AnnouncementServiceImpl.java
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.AnnouncementDto;
import com.polstat.himadastis.entity.Announcement;
import com.polstat.himadastis.entity.Announcement.AnnouncementStatus;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.mapper.AnnouncementMapper;
import com.polstat.himadastis.repository.AnnouncementRepository;
import com.polstat.himadastis.repository.HimadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AnnouncementServiceImpl implements AnnouncementService {

    @Autowired
    private AnnouncementRepository announcementRepository;

    @Autowired
    private HimadaRepository himadaRepository;

    @Override
    @Transactional
    public AnnouncementDto createAnnouncement(AnnouncementDto announcementDto) {
        Himada himada = himadaRepository.findById(announcementDto.getHimadaId())
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));

        Announcement announcement = AnnouncementMapper.toEntity(announcementDto, himada);
        Announcement savedAnnouncement = announcementRepository.save(announcement);
        return AnnouncementMapper.toDto(savedAnnouncement);
    }

    @Override
    public AnnouncementDto getAnnouncementById(Long id) {
        Announcement announcement = announcementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Announcement tidak ditemukan"));
        return AnnouncementMapper.toDto(announcement);
    }

    @Override
    public List<AnnouncementDto> getAnnouncementsByHimada(Long himadaId) {
        return announcementRepository.findByHimadaId(himadaId).stream()
                .map(AnnouncementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnouncementDto> getActiveAnnouncements(Long himadaId) {
        return announcementRepository.findActiveAnnouncements(himadaId, LocalDateTime.now()).stream()
                .map(AnnouncementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AnnouncementDto> getUrgentAnnouncements(Long himadaId) {
        return announcementRepository.findUrgentAnnouncements(himadaId, LocalDateTime.now()).stream()
                .map(AnnouncementMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public AnnouncementDto updateAnnouncement(Long id, AnnouncementDto announcementDto) {
        Announcement announcement = announcementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Announcement tidak ditemukan"));

        announcement.setTitle(announcementDto.getTitle());
        announcement.setContent(announcementDto.getContent());
        announcement.setType(announcementDto.getType());
        announcement.setStatus(announcementDto.getStatus());
        announcement.setPriority(announcementDto.getPriority());
        announcement.setExpiredAt(announcementDto.getExpiredAt());

        Announcement updatedAnnouncement = announcementRepository.save(announcement);
        return AnnouncementMapper.toDto(updatedAnnouncement);
    }

    @Override
    @Transactional
    public void deleteAnnouncement(Long id) {
        if (!announcementRepository.existsById(id)) {
            throw new RuntimeException("Announcement tidak ditemukan");
        }
        announcementRepository.deleteById(id);
    }

    @Override
    @Transactional
    public AnnouncementDto publishAnnouncement(Long id) {
        Announcement announcement = announcementRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Announcement tidak ditemukan"));

        announcement.setStatus(AnnouncementStatus.PUBLISHED);
        announcement.setPublishedAt(LocalDateTime.now());

        Announcement publishedAnnouncement = announcementRepository.save(announcement);
        return AnnouncementMapper.toDto(publishedAnnouncement);
    }
}
