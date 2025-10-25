// ============================================
// 3. HimadaService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.HimadaDto;
import java.util.List;

public interface HimadaService {
    HimadaDto createHimada(HimadaDto himadaDto);
    HimadaDto getHimadaById(Long id);
    HimadaDto getHimadaByCode(String code);
    List<HimadaDto> getAllHimadas();
    List<HimadaDto> getActiveHimadas();
    HimadaDto updateHimada(Long id, HimadaDto himadaDto);
    void deleteHimada(Long id);
}