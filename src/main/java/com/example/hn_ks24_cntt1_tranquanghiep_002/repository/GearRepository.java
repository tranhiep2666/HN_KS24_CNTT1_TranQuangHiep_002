package com.example.hn_ks24_cntt1_tranquanghiep_002.repository;

import com.example.hn_ks24_cntt1_tranquanghiep_002.model.entity.GamingGear;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface GearRepository extends JpaRepository<GamingGear,Long> {
    Optional<GamingGear> findByIdAndIs_DeletedFalse(Long id);
    Page<GamingGear> findByIs_DeletedFalse (Pageable pageable);
    Page<GamingGear> findByProductNameContainingIgnoreCaseAndIs_DeletedFalse(
            String ProductName,
            Pageable pageable);
}
