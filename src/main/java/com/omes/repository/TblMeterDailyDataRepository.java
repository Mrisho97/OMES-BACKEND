package com.omes.repository;

import com.omes.entity.TblMeterDailyData;
import com.omes.entity.TblMeterDailyDataId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TblMeterDailyDataRepository extends JpaRepository<TblMeterDailyData, TblMeterDailyDataId> {

    // JPQL query to fetch all records for a meter ordered by DateTime descending
    @Query("SELECT t FROM TblMeterDailyData t WHERE t.serialNumber = :serialNumber ORDER BY t.dateTime DESC")
    List<TblMeterDailyData> findBySerialNumberOrderByDateTimeDesc(@Param("serialNumber") Long serialNumber);
}
