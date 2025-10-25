// ============================================
// 11. AnnouncementService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.AnnouncementDto;
import com.polstat.himadastis.entity.Announcement.AnnouncementStatus;
import java.util.List;

public interface AnnouncementService {
    AnnouncementDto createAnnouncement(AnnouncementDto announcementDto);
    AnnouncementDto getAnnouncementById(Long id);
    List<AnnouncementDto> getAnnouncementsByHimada(Long himadaId);
    List<AnnouncementDto> getActiveAnnouncements(Long himadaId);
    List<AnnouncementDto> getUrgentAnnouncements(Long himadaId);
    AnnouncementDto updateAnnouncement(Long id, AnnouncementDto announcementDto);
    void deleteAnnouncement(Long id);
    AnnouncementDto publishAnnouncement(Long id);
}