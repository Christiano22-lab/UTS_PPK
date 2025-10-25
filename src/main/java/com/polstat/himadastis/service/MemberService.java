// ============================================
// 5. MemberService.java (Interface)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.MemberDto;
import com.polstat.himadastis.entity.Member.MemberStatus;
import java.util.List;

public interface MemberService {
    MemberDto createMember(MemberDto memberDto);
    MemberDto getMemberById(Long id);
    MemberDto getMemberByNim(String nim);
    List<MemberDto> getMembersByHimada(Long himadaId);
    List<MemberDto> getMembersByHimadaAndStatus(Long himadaId, MemberStatus status);
    List<MemberDto> searchMembers(Long himadaId, String keyword);
    MemberDto updateMember(Long id, MemberDto memberDto);
    void deleteMember(Long id);
    Long countMembersByStatus(Long himadaId, MemberStatus status);
}