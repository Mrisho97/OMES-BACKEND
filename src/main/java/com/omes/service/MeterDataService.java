package com.omes.service;

import com.omes.entity.MeterMonitor;
import com.omes.entity.Tariff;
import com.omes.entity.TblMeterDailyData;
import com.omes.repository.MeterMonitorRepository;
import com.omes.repository.TariffRepository;
import com.omes.repository.TblMeterDailyDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class MeterDataService {

    @Autowired
    private TblMeterDailyDataRepository meterDailyDataRepository;

    @Autowired
    private MeterMonitorRepository meterMonitorRepository;

    @Autowired
    private TariffRepository tariffRepository;

    public Map<String, Object> getMeterData(Long meterNumber, Integer tariffIndex) {
        Map<String, Object> response = new HashMap<>();

        // Fetch all records for the meter ordered by DateTime descending
        List<TblMeterDailyData> dailyDataList = meterDailyDataRepository.findBySerialNumberOrderByDateTimeDesc(meterNumber);

        if (dailyDataList.isEmpty()) {
            response.put("error", "No data found for provided meter number.");
            return response;
        }

        // Pick the first record (latest)
        TblMeterDailyData dailyData = dailyDataList.get(0);
        Double energyMain = dailyData.getEnergyMain();

        // Fetch MeterMonitor
        Optional<MeterMonitor> monitorOpt = meterMonitorRepository.findById(meterNumber);
        if (!monitorOpt.isPresent()) {
            response.put("error", "MeterMonitor data not found.");
            return response;
        }
        Double cutoffSender = monitorOpt.get().getCurrentTanescoCutoffReading();
        Double creditsRemaining = cutoffSender - energyMain;

        response.put("EnergyMain", energyMain);
        response.put("CurrentTanescoCutoffReading", cutoffSender);
        response.put("creditsRemaining", creditsRemaining);

        // Fetch Tariff
        Optional<Tariff> tariffOpt = tariffRepository.findById(tariffIndex);
        if (tariffOpt.isPresent()) {
            Tariff tariff = tariffOpt.get();
            response.put("index_type", tariff.getIndexType());
            response.put("price", tariff.getPrice());
        }

        return response;
    }
}
