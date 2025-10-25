// ============================================
// 3. MemberRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.Member;
import com.polstat.himadastis.entity.Member.MemberStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface MemberRepository extends JpaRepository<Member, Long> {
    Optional<Member> findByNim(String nim);
    List<Member> findByHimadaId(Long himadaId);
    List<Member> findByHimadaIdAndStatus(Long himadaId, MemberStatus status);
    List<Member> findByUserId(Long userId);
    Boolean existsByNim(String nim);

    @Query("SELECT m FROM Member m WHERE m.himada.id = :himadaId AND " +
            "(LOWER(m.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(m.nim) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    List<Member> searchMembersByHimada(@Param("himadaId") Long himadaId,
                                       @Param("keyword") String keyword);

    @Query("SELECT COUNT(m) FROM Member m WHERE m.himada.id = :himadaId AND m.status = :status")
    Long countByHimadaIdAndStatus(@Param("himadaId") Long himadaId,
                                  @Param("status") MemberStatus status);
}