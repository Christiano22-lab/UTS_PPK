// ============================================
// 2. HimadaRepository.java
// ============================================
package com.polstat.himadastis.repository;

import com.polstat.himadastis.entity.Himada;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface HimadaRepository extends JpaRepository<Himada, Long> {
    Optional<Himada> findByCode(String code);
    List<Himada> findByIsActive(Boolean isActive);
    List<Himada> findByProvince(String province);
    Boolean existsByCode(String code);
}