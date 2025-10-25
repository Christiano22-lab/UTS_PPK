// ============================================
// 14. MaterialServiceImpl.java
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.MaterialDto;
import com.polstat.himadastis.entity.Material;
import com.polstat.himadastis.entity.Material.MaterialType;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.mapper.MaterialMapper;
import com.polstat.himadastis.repository.MaterialRepository;
import com.polstat.himadastis.repository.HimadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MaterialServiceImpl implements MaterialService {

    @Autowired
    private MaterialRepository materialRepository;

    @Autowired
    private HimadaRepository himadaRepository;

    @Override
    @Transactional
    public MaterialDto createMaterial(MaterialDto materialDto) {
        Himada himada = himadaRepository.findById(materialDto.getHimadaId())
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));

        Material material = MaterialMapper.toEntity(materialDto, himada);
        Material savedMaterial = materialRepository.save(material);
        return MaterialMapper.toDto(savedMaterial);
    }

    @Override
    public MaterialDto getMaterialById(Long id) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material tidak ditemukan"));
        return MaterialMapper.toDto(material);
    }

    @Override
    public List<MaterialDto> getMaterialsByHimada(Long himadaId) {
        return materialRepository.findByHimadaId(himadaId).stream()
                .map(MaterialMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MaterialDto> getMaterialsByType(Long himadaId, MaterialType type) {
        return materialRepository.findByHimadaIdAndType(himadaId, type).stream()
                .map(MaterialMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MaterialDto> searchMaterials(Long himadaId, String keyword) {
        return materialRepository.searchMaterials(himadaId, keyword).stream()
                .map(MaterialMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MaterialDto updateMaterial(Long id, MaterialDto materialDto) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material tidak ditemukan"));

        material.setTitle(materialDto.getTitle());
        material.setDescription(materialDto.getDescription());
        material.setType(materialDto.getType());
        material.setCategory(materialDto.getCategory());
        material.setFileUrl(materialDto.getFileUrl());
        material.setFileName(materialDto.getFileName());
        material.setFileSize(materialDto.getFileSize());

        Material updatedMaterial = materialRepository.save(material);
        return MaterialMapper.toDto(updatedMaterial);
    }

    @Override
    @Transactional
    public void deleteMaterial(Long id) {
        if (!materialRepository.existsById(id)) {
            throw new RuntimeException("Material tidak ditemukan");
        }
        materialRepository.deleteById(id);
    }

    @Override
    @Transactional
    public void incrementDownloadCount(Long id) {
        Material material = materialRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Material tidak ditemukan"));

        int currentCount = material.getDownloadCount() != null ? material.getDownloadCount() : 0;
        material.setDownloadCount(currentCount + 1);
        materialRepository.save(material);
    }
}