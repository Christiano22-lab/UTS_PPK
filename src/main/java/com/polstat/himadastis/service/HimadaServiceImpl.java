// ============================================
// 4. HimadaServiceImpl.java (Implementation)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.HimadaDto;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.mapper.HimadaMapper;
import com.polstat.himadastis.repository.HimadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class HimadaServiceImpl implements HimadaService {

    @Autowired
    private HimadaRepository himadaRepository;

    @Override
    @Transactional
    public HimadaDto createHimada(HimadaDto himadaDto) {
        if (himadaRepository.existsByCode(himadaDto.getCode())) {
            throw new RuntimeException("Kode himada sudah digunakan");
        }

        Himada himada = HimadaMapper.toEntity(himadaDto);
        Himada savedHimada = himadaRepository.save(himada);
        return HimadaMapper.toDto(savedHimada);
    }

    @Override
    public HimadaDto getHimadaById(Long id) {
        Himada himada = himadaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));
        return HimadaMapper.toDto(himada);
    }

    @Override
    public HimadaDto getHimadaByCode(String code) {
        Himada himada = himadaRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));
        return HimadaMapper.toDto(himada);
    }

    @Override
    public List<HimadaDto> getAllHimadas() {
        return himadaRepository.findAll().stream()
                .map(HimadaMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<HimadaDto> getActiveHimadas() {
        return himadaRepository.findByIsActive(true).stream()
                .map(HimadaMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public HimadaDto updateHimada(Long id, HimadaDto himadaDto) {
        Himada himada = himadaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));

        himada.setName(himadaDto.getName());
        himada.setDescription(himadaDto.getDescription());
        himada.setProvince(himadaDto.getProvince());
        himada.setLogoUrl(himadaDto.getLogoUrl());
        himada.setContactPhone(himadaDto.getContactPhone());
        himada.setContactEmail(himadaDto.getContactEmail());
        himada.setIsActive(himadaDto.getIsActive());

        Himada updatedHimada = himadaRepository.save(himada);
        return HimadaMapper.toDto(updatedHimada);
    }

    @Override
    @Transactional
    public void deleteHimada(Long id) {
        if (!himadaRepository.existsById(id)) {
            throw new RuntimeException("Himada tidak ditemukan");
        }
        himadaRepository.deleteById(id);
    }
}