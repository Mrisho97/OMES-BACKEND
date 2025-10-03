package com.omes.repository;

import com.omes.entity.TblMeterDailyData;
import com.omes.entity.TblMeterDailyDataId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SendUnitsDailyDataRepository extends JpaRepository<TblMeterDailyData, TblMeterDailyDataId> {

    // Get the latest record for a given SerialNumber
    Optional<TblMeterDailyData> findTopBySerialNumberOrderByDateTimeDesc(Long serialNumber);

}
