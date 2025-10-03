package com.omes.service;

import com.omes.entity.StandbyService;
import com.omes.repository.StandbyServiceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class AddWalletService {

    private final StandbyServiceRepository standbyRepo;

    public AddWalletService(StandbyServiceRepository standbyRepo) {
        this.standbyRepo = standbyRepo;
    }

    @Transactional
    public Map<String, Object> updateWallet(Long meterNumber, Integer walletAmount) {
        Map<String, Object> response = new HashMap<>();

        if (meterNumber == null || walletAmount == null) {
            response.put("success", false);
            response.put("message", "Missing required fields.");
            return response;
        }

        try {
            Optional<StandbyService> standbyOpt = standbyRepo.findByMeterNumber(meterNumber);
            if (standbyOpt.isPresent()) {
                StandbyService standby = standbyOpt.get();
                standby.setWallet(walletAmount);
                standbyRepo.save(standby);

                response.put("success", true);
                response.put("message", "Wallet updated successfully.");
            } else {
                response.put("success", false);
                response.put("message", "Meter not found.");
            }
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "Server error: " + e.getMessage());
        }

        return response;
    }
}
