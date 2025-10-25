// ============================================
// 3. MemberController.java
// ============================================
package com.polstat.himadastis.controller;

import com.polstat.himadastis.dto.ApiResponseDto;
import com.polstat.himadastis.dto.MemberDto;
import com.polstat.himadastis.entity.Member.MemberStatus;
import com.polstat.himadastis.service.MemberService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    @Autowired
    private MemberService memberService;

    @PostMapping
    public ResponseEntity<ApiResponseDto<MemberDto>> createMember(@RequestBody @Valid MemberDto memberDto) {
        try {
            MemberDto created = memberService.createMember(memberDto);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponseDto.success(created, "Member berhasil ditambahkan"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto<MemberDto>> getMemberById(@PathVariable Long id) {
        try {
            MemberDto member = memberService.getMemberById(id);
            return ResponseEntity.ok(ApiResponseDto.success(member, "Data member ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/nim/{nim}")
    public ResponseEntity<ApiResponseDto<MemberDto>> getMemberByNim(@PathVariable String nim) {
        try {
            MemberDto member = memberService.getMemberByNim(nim);
            return ResponseEntity.ok(ApiResponseDto.success(member, "Data member ditemukan"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/himada/{himadaId}")
    public ResponseEntity<ApiResponseDto<List<MemberDto>>> getMembersByHimada(@PathVariable Long himadaId) {
        List<MemberDto> members = memberService.getMembersByHimada(himadaId);
        return ResponseEntity.ok(ApiResponseDto.success(members, "Data member himada"));
    }

    @GetMapping("/himada/{himadaId}/status/{status}")
    public ResponseEntity<ApiResponseDto<List<MemberDto>>> getMembersByHimadaAndStatus(
            @PathVariable Long himadaId,
            @PathVariable MemberStatus status) {
        List<MemberDto> members = memberService.getMembersByHimadaAndStatus(himadaId, status);
        return ResponseEntity.ok(ApiResponseDto.success(members, "Data member berdasarkan status"));
    }

    @GetMapping("/himada/{himadaId}/search")
    public ResponseEntity<ApiResponseDto<List<MemberDto>>> searchMembers(
            @PathVariable Long himadaId,
            @RequestParam String keyword) {
        List<MemberDto> members = memberService.searchMembers(himadaId, keyword);
        return ResponseEntity.ok(ApiResponseDto.success(members, "Hasil pencarian member"));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDto<MemberDto>> updateMember(
            @PathVariable Long id,
            @RequestBody @Valid MemberDto memberDto) {
        try {
            MemberDto updated = memberService.updateMember(id, memberDto);
            return ResponseEntity.ok(ApiResponseDto.success(updated, "Member berhasil diupdate"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponseDto<Void>> deleteMember(@PathVariable Long id) {
        try {
            memberService.deleteMember(id);
            return ResponseEntity.ok(ApiResponseDto.success(null, "Member berhasil dihapus"));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(ApiResponseDto.error(e.getMessage()));
        }
    }

    @GetMapping("/himada/{himadaId}/count/{status}")
    public ResponseEntity<ApiResponseDto<Long>> countMembersByStatus(
            @PathVariable Long himadaId,
            @PathVariable MemberStatus status) {
        Long count = memberService.countMembersByStatus(himadaId, status);
        return ResponseEntity.ok(ApiResponseDto.success(count, "Jumlah member"));
    }
}