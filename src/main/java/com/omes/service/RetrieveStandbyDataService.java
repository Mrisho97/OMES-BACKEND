package com.omes.service;

import com.omes.entity.StandbyService;
import com.omes.entity.Tariff;
import com.omes.repository.StandbyServiceRepository;
import com.omes.repository.TariffRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class RetrieveStandbyDataService {

    private final StandbyServiceRepository standbyRepo;
    private final TariffRepository tariffRepo;

    public RetrieveStandbyDataService(StandbyServiceRepository standbyRepo,
                                      TariffRepository tariffRepo) {
        this.standbyRepo = standbyRepo;
        this.tariffRepo = tariffRepo;
    }

    public Map<String, Object> retrieveStandbyData(Long meterNumber, Integer tariffIndex) {
        Map<String, Object> response = new HashMap<>();

        // Check if parameters are missing
        if (meterNumber == null || tariffIndex == null) {
            response.put("error", "Missing parameters: meternumber and tariffindex required.");
            return response;
        }

        // Step 1: Retrieve standby service
        Optional<StandbyService> standbyOpt = standbyRepo.findByMeterNumber(meterNumber);
        if (standbyOpt.isEmpty()) {
            response.put("error", "No standby service found for this meter number.");
            return response;
        }
        StandbyService standby = standbyOpt.get();

        // Step 2: Retrieve tariff
        Optional<Tariff> tariffOpt = tariffRepo.findById(tariffIndex);
        if (tariffOpt.isEmpty()) {
            response.put("error", "No tariff found for this index.");
            return response;
        }
        Tariff tariff = tariffOpt.get();

        // Step 3: Build response (convert numeric values properly)
        response.put("wallet", standby.getWallet() != null ? standby.getWallet().doubleValue() : 0.0);
        response.put("standbyamount", standby.getStandbyAmount() != null ? standby.getStandbyAmount().doubleValue() : 0.0);
        response.put("standbyunits", standby.getStandbyUnits() != null ? standby.getStandbyUnits().doubleValue() : 0.0);
        response.put("price", tariff.getPrice() != null ? tariff.getPrice().doubleValue() : 0.0);
        response.put("success", true);

        return response;
    }
}
