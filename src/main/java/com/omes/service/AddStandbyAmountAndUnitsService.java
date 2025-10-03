package com.omes.service;

import com.omes.entity.StandbyService;
import com.omes.repository.StandbyServiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AddStandbyAmountAndUnitsService {

    private final StandbyServiceRepository standbyRepo;

    public AddStandbyAmountAndUnitsService(StandbyServiceRepository standbyRepo) {
        this.standbyRepo = standbyRepo;
    }

    @Transactional
    public Map<String, Object> addStandbyAmountAndUnits(Long meterNumber, Double standbyUnits, Integer standbyAmount) {
        Map<String, Object> response = new HashMap<>();

        if (meterNumber == null || standbyUnits == null || standbyAmount == null) {
            response.put("success", false);
            response.put("message", "Missing required fields.");
            return response;
        }

        Optional<StandbyService> standbyOpt = standbyRepo.findByMeterNumber(meterNumber);
        if (standbyOpt.isEmpty()) {
            response.put("success", false);
            response.put("message", "Standby service not found for this meter number.");
            return response;
        }

        StandbyService standby = standbyOpt.get();
        standby.setStandbyAmount(standbyAmount);
        // Safe conversion: Double -> BigDecimal
        standby.setStandbyUnits(standbyUnits != null ? BigDecimal.valueOf(standbyUnits) : BigDecimal.ZERO);
        standby.setStatus("processing");

        standbyRepo.save(standby);

        response.put("success", true);
        response.put("message", "Standby service updated successfully.");
        return response;
    }
}
