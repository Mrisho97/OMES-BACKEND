package com.omes.service;

import com.omes.entity.MeterMonitor;
import com.omes.entity.TblMeterDailyData;
import com.omes.repository.SendUnitsDailyDataRepository;
import com.omes.repository.SendUnitsMeterMonitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class SendUnitsService {

    private final SendUnitsDailyDataRepository dailyDataRepo;
    private final SendUnitsMeterMonitorRepository meterMonitorRepo;

    public SendUnitsService(SendUnitsDailyDataRepository dailyDataRepo,
                            SendUnitsMeterMonitorRepository meterMonitorRepo) {
        this.dailyDataRepo = dailyDataRepo;
        this.meterMonitorRepo = meterMonitorRepo;
    }

    @Transactional
    public String transferUnits(Long senderMeter, Long receiverMeter, Double unitsToShift) {
        // Step 1: Fetch latest EnergyMain for sender
        Optional<TblMeterDailyData> senderDailyDataOpt =
                dailyDataRepo.findTopBySerialNumberOrderByDateTimeDesc(senderMeter);

        double energyMain = senderDailyDataOpt.map(TblMeterDailyData::getEnergyMain).orElse(0.0);

        // Step 2: Fetch sender's MeterMonitor cutoff
        Optional<MeterMonitor> senderMonitorOpt = meterMonitorRepo.findByMeterID(senderMeter);
        if (senderMonitorOpt.isEmpty()) {
            return "Sender meter not found";
        }
        MeterMonitor senderMonitor = senderMonitorOpt.get();
        double cutoffSender = Optional.ofNullable(senderMonitor.getCurrentTanescoCutoffReading()).orElse(0.0);

        // Step 3: Calculate credits remaining
        double creditsRemaining = cutoffSender - energyMain;
        if (unitsToShift > creditsRemaining) {
            return "Invalid credits, your current remaining credits are " + creditsRemaining + " KWH.";
        }

        // Step 4: Fetch receiver monitor
        Optional<MeterMonitor> receiverMonitorOpt = meterMonitorRepo.findByMeterID(receiverMeter);
        if (receiverMonitorOpt.isEmpty()) {
            return "Receiver meter not found";
        }
        MeterMonitor receiverMonitor = receiverMonitorOpt.get();

        // Step 5: Update both sender & receiver cutoff readings
        senderMonitor.setCurrentTanescoCutoffReading(cutoffSender - unitsToShift);
        receiverMonitor.setCurrentTanescoCutoffReading(
                Optional.ofNullable(receiverMonitor.getCurrentTanescoCutoffReading()).orElse(0.0) + unitsToShift
        );

        meterMonitorRepo.save(senderMonitor);
        meterMonitorRepo.save(receiverMonitor);

        return "Successfully transferred " + unitsToShift + " KWH from " + senderMeter + " to " + receiverMeter + ".";
    }
}
