// ============================================
// 6. MemberServiceImpl.java (Implementation)
// ============================================
package com.polstat.himadastis.service;

import com.polstat.himadastis.dto.MemberDto;
import com.polstat.himadastis.entity.Member;
import com.polstat.himadastis.entity.Member.MemberStatus;
import com.polstat.himadastis.entity.User;
import com.polstat.himadastis.entity.Himada;
import com.polstat.himadastis.mapper.MemberMapper;
import com.polstat.himadastis.repository.MemberRepository;
import com.polstat.himadastis.repository.UserRepository;
import com.polstat.himadastis.repository.HimadaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class MemberServiceImpl implements MemberService {

    @Autowired
    private MemberRepository memberRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private HimadaRepository himadaRepository;

    @Override
    @Transactional
    public MemberDto createMember(MemberDto memberDto) {
        if (memberRepository.existsByNim(memberDto.getNim())) {
            throw new RuntimeException("NIM sudah terdaftar");
        }

        User user = userRepository.findById(memberDto.getUserId())
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));

        Himada himada = himadaRepository.findById(memberDto.getHimadaId())
                .orElseThrow(() -> new RuntimeException("Himada tidak ditemukan"));

        Member member = MemberMapper.toEntity(memberDto, user, himada);
        Member savedMember = memberRepository.save(member);
        return MemberMapper.toDto(savedMember);
    }

    @Override
    public MemberDto getMemberById(Long id) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member tidak ditemukan"));
        return MemberMapper.toDto(member);
    }

    @Override
    public MemberDto getMemberByNim(String nim) {
        Member member = memberRepository.findByNim(nim)
                .orElseThrow(() -> new RuntimeException("Member tidak ditemukan"));
        return MemberMapper.toDto(member);
    }

    @Override
    public List<MemberDto> getMembersByHimada(Long himadaId) {
        return memberRepository.findByHimadaId(himadaId).stream()
                .map(MemberMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MemberDto> getMembersByHimadaAndStatus(Long himadaId, MemberStatus status) {
        return memberRepository.findByHimadaIdAndStatus(himadaId, status).stream()
                .map(MemberMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<MemberDto> searchMembers(Long himadaId, String keyword) {
        return memberRepository.searchMembersByHimada(himadaId, keyword).stream()
                .map(MemberMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public MemberDto updateMember(Long id, MemberDto memberDto) {
        Member member = memberRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Member tidak ditemukan"));

        member.setName(memberDto.getName());
        member.setGeneration(memberDto.getGeneration());
        member.setMajor(memberDto.getMajor());
        member.setPhoneNumber(memberDto.getPhoneNumber());
        member.setAddress(memberDto.getAddress());
        member.setStatus(memberDto.getStatus());
        member.setPosition(memberDto.getPosition());
        member.setProfilePictureUrl(memberDto.getProfilePictureUrl());

        Member updatedMember = memberRepository.save(member);
        return MemberMapper.toDto(updatedMember);
    }

    @Override
    @Transactional
    public void deleteMember(Long id) {
        if (!memberRepository.existsById(id)) {
            throw new RuntimeException("Member tidak ditemukan");
        }
        memberRepository.deleteById(id);
    }

    @Override
    public Long countMembersByStatus(Long himadaId, MemberStatus status) {
        return memberRepository.countByHimadaIdAndStatus(himadaId, status);
    }
}