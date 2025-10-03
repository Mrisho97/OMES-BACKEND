package com.omes.repository;

import com.omes.entity.MeterMonitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SendUnitsMeterMonitorRepository extends JpaRepository<MeterMonitor, Long> {

    @Query("SELECT m FROM MeterMonitor m WHERE m.meterID = :meterID")
    Optional<MeterMonitor> findByMeterID(@Param("meterID") Long meterID);
}
