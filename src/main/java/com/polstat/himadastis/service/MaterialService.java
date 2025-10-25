// ============================================
// 13. MaterialService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.MaterialDto;
import com.polstat.himadastis.entity.Material.MaterialType;
import java.util.List;

public interface MaterialService {
    MaterialDto createMaterial(MaterialDto materialDto);
    MaterialDto getMaterialById(Long id);
    List<MaterialDto> getMaterialsByHimada(Long himadaId);
    List<MaterialDto> getMaterialsByType(Long himadaId, MaterialType type);
    List<MaterialDto> searchMaterials(Long himadaId, String keyword);
    MaterialDto updateMaterial(Long id, MaterialDto materialDto);
    void deleteMaterial(Long id);
    void incrementDownloadCount(Long id);
}