package com.omes.service;

import com.omes.entity.MeterMonitor;
import com.omes.entity.Token;
import com.omes.repository.MeterMonitorRepository;
import com.omes.repository.TokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class UpdateStatusService {

    @Autowired
    private TokenRepository tokenRepository;

    @Autowired
    private MeterMonitorRepository meterMonitorRepository;

    @Transactional
    public Map<String, Object> updateStatus(String tokenValue, Long meternumber, Double units, String status) {
        Map<String, Object> response = new HashMap<>();

        // 1. Fetch Token
        Token token = tokenRepository.findByTokenAndMeternumber(tokenValue, meternumber).orElse(null);
        if (token == null) {
            response.put("error", "Token not found for this meter.");
            return response;
        }

        // Update token status
        token.setStatus(status);
        token.setEntertime(LocalDateTime.now());
        tokenRepository.save(token);

        // 2. Update MeterMonitor
        MeterMonitor monitor = meterMonitorRepository.findById(meternumber).orElse(null);
        if (monitor == null) {
            response.put("error", "MeterMonitor not found.");
            return response;
        }

        Double currentReading = monitor.getCurrentTanescoCutoffReading() != null ? monitor.getCurrentTanescoCutoffReading() : 0.0;
        monitor.setCurrentLastTanescoCutoffReading(currentReading);
        monitor.setCurrentTanescoCutoffReading(currentReading + units);

        meterMonitorRepository.save(monitor);

        response.put("success", "Token status updated and meter updated successfully.");
        return response;
    }
}
