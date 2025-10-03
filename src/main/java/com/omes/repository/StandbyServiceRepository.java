package com.omes.repository;

import com.omes.entity.StandbyService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StandbyServiceRepository extends JpaRepository<StandbyService, Integer> {
    Optional<StandbyService> findByMeterNumber(Long meterNumber);
}
