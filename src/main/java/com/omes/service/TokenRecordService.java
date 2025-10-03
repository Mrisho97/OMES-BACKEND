package com.omes.service;

import com.omes.entity.Token;
import com.omes.entity.MeterMonitor;
import com.omes.repository.TokenRepository;
import com.omes.repository.MeterMonitorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class TokenRecordService {

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private MeterMonitorRepository meterMonitorRepository;

    public String saveTokenAndUpdateMeter(Token token) {
        try {
            // 1️⃣ Set transaction time and save token
            token.setTransactiontime(LocalDateTime.now());
            tokenRepository.save(token);

            // 2️⃣ Find MeterMonitor by MeterID
            Optional<MeterMonitor> monitorOpt = meterMonitorRepository.findById(token.getMeternumber());
            if (monitorOpt.isEmpty()) {
                throw new RuntimeException("Meter not found in MeterMonitor");
            }

            MeterMonitor monitor = monitorOpt.get();

            // 3️⃣ Get token units (use 0 if null)
            Double units = token.getUnits() != null ? token.getUnits() : 0.0;

            // 4️⃣ Get current Tanesco reading (use 0 if null)
            Double currentReading = monitor.getCurrentTanescoCutoffReading() != null ?
                    monitor.getCurrentTanescoCutoffReading() : 0.0;

            // 5️⃣ Update MeterMonitor readings
            monitor.setCurrentLastTanescoCutoffReading(currentReading);
            monitor.setCurrentTanescoCutoffReading(currentReading + units);

            // 6️⃣ Save updated monitor
            meterMonitorRepository.save(monitor);

            return "Token recorded and meter updated successfully.";
        } catch (Exception e) {
            throw new RuntimeException("Error saving token and updating meter: " + e.getMessage());
        }
    }
}
