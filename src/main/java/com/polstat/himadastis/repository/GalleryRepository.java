// ============================================
// 8. GalleryRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.Gallery;
import com.polstat.himadastis.entity.Gallery.MediaType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface GalleryRepository extends JpaRepository<Gallery, Long> {
    List<Gallery> findByHimadaId(Long himadaId);
    List<Gallery> findByHimadaIdAndType(Long himadaId, MediaType type);
    List<Gallery> findByEventId(Long eventId);

    @Query("SELECT g FROM Gallery g WHERE g.himada.id = :himadaId " +
            "ORDER BY g.createdAt DESC")
    List<Gallery> findRecentGalleries(@Param("himadaId") Long himadaId);
}