// ============================================
// 7. MaterialController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.MaterialDto;
import com.polstat.himadastis.entity.Material.MaterialType;
import com.polstat.himadastis.service.MaterialService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/materials")
public class MaterialController {

    @Autowired
    private MaterialService materialService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<MaterialDto>> createMaterial(
            @RequestBody @Valid MaterialDto materialDto) {
        try {
            MaterialDto created = materialService.createMaterial(materialDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(created, "Material berhasil diupload"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<MaterialDto>> getMaterialById(@PathVariable Long id) {
        try {
            MaterialDto material = materialService.getMaterialById(id);
            return ResponseEntity.ok(ApiResponseDto.success(material, "Data material ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/himada/{himadaId}")
    public ResponseEntity<ApiResponseDto<List<MaterialDto>>> getMaterialsByHimada(
            @PathVariable Long himadaId) {
        List<MaterialDto> materials = materialService.getMaterialsByHimada(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(materials, "Data material himada"));
    }

    @GetMapping("/himada/{himadaId}/type/{type}")
    public ResponseEntity<ApiResponseDto<List<MaterialDto>>> getMaterialsByType(
            @PathVariable Long himadaId,
            @PathVariable MaterialType type) {
        List<MaterialDto> materials = materialService.getMaterialsByType(himadaId, type);
        return ResponseEntity.ok(ApiResponseDto.success(materials, "Data material berdasarkan tipe"));
    }

    @GetMapping("/himada/{himadaId}/search")
    public ResponseEntity<ApiResponseDto<List<MaterialDto>>> searchMaterials(
            @PathVariable Long himadaId,
            @RequestParam String keyword) {
        List<MaterialDto> materials = materialService.searchMaterials(himadaId, keyword);
        return ResponseEntity.ok(ApiResponseDto.success(materials, "Hasil pencarian material"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<MaterialDto>> updateMaterial(
            @PathVariable Long id,
            @RequestBody @Valid MaterialDto materialDto) {
        try {
            MaterialDto updated = materialService.updateMaterial(id, materialDto);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Material berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @PostMapping("/{id}/download")
    public ResponseEntity<ApiResponseDto<Void>> incrementDownloadCount(@PathVariable Long id) {
        try {
            materialService.incrementDownloadCount(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Download count updated"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deleteMaterial(@PathVariable Long id) {
        try {
            materialService.deleteMaterial(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Material berhasil dihapus"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }
}
