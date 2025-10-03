package com.omes.repository;

import com.omes.entity.MeterMonitor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MeterMonitorRepository extends JpaRepository<MeterMonitor, Long> {
}
