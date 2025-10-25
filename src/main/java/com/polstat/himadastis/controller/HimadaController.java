// ============================================
// 2. HimadaController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.HimadaDto;
import com.polstat.himadastis.service.HimadaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/himadas")
public class HimadaController {

    @Autowired
    private HimadaService himadaService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<HimadaDto>> createHimada(@RequestBody @Valid HimadaDto himadaDto) {
        try {
            HimadaDto created = himadaService.createHimada(himadaDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(created, "Himada berhasil dibuat"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<HimadaDto>> getHimadaById(@PathVariable Long id) {
        try {
            HimadaDto himada = himadaService.getHimadaById(id);
            return ResponseEntity.ok(ApiResponseDto.success(himada, "Data himada ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ApiResponseDto<HimadaDto>> getHimadaByCode(@PathVariable String code) {
        try {
            HimadaDto himada = himadaService.getHimadaByCode(code);
            return ResponseEntity.ok(ApiResponseDto.success(himada, "Data himada ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<ApiResponseDto<List<HimadaDto>>> getAllHimadas() {
        List<HimadaDto> himadas = himadaService.getAllHimadas();
        return ResponseEntity.ok(ApiResponseDto.success(himadas, "Data semua himada"));
    }

    @GetMapping("/active")
    public ResponseEntity<ApiResponseDto<List<HimadaDto>>> getActiveHimadas() {
        List<HimadaDto> himadas = himadaService.getActiveHimadas();
        return ResponseEntity.ok(ApiResponseDto.success(himadas, "Data himada aktif"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<HimadaDto>> updateHimada(
            @PathVariable Long id,
            @RequestBody @Valid HimadaDto himadaDto) {
        try {
            HimadaDto updated = himadaService.updateHimada(id, himadaDto);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Himada berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deleteHimada(@PathVariable Long id) {
        try {
            himadaService.deleteHimada(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Himada berhasil dihapus"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }
}