// ============================================
// 7. MaterialRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.Material;
import com.polstat.himadastis.entity.Material.MaterialType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MaterialRepository extends JpaRepository<Material, Long> {
    List<Material> findByHimadaId(Long himadaId);
    List<Material> findByHimadaIdAndType(Long himadaId, MaterialType type);
    List<Material> findByHimadaIdAndCategory(Long himadaId, String category);

    @Query("SELECT m FROM Material m WHERE m.himada.id = :himadaId AND " +
            "(LOWER(m.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(m.description) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Material> searchMaterials(@Param("himadaId") Long himadaId,
                                   @Param("keyword") String keyword);

    @Query("SELECT m FROM Material m WHERE m.himada.id = :himadaId " +
            "ORDER BY m.downloadCount DESC")
    List<Material> findMostDownloaded(@Param("himadaId") Long himadaId);

    @Query("SELECT DISTINCT m.category FROM Material m WHERE m.himada.id = :himadaId")
    List<String> findDistinctCategories(@Param("himadaId") Long himadaId);
}