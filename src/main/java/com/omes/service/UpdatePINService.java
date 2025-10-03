package com.omes.service;

import com.omes.entity.UserMeter;
import com.omes.repository.UserMeterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class UpdatePINService {

    private final UserMeterRepository userMeterRepository;

    public UpdatePINService(UserMeterRepository userMeterRepository) {
        this.userMeterRepository = userMeterRepository;
    }

    @Transactional
    public Map<String, Object> updatePIN(Long meterNumber, String pin) {
        Map<String, Object> response = new HashMap<>();

        if (meterNumber == null || pin == null || pin.isEmpty()) {
            response.put("success", false);
            response.put("message", "Missing required fields: meternumber and pin");
            return response;
        }

        Optional<UserMeter> optionalMeter = userMeterRepository.findById(meterNumber);

        if (optionalMeter.isPresent()) {
            UserMeter meter = optionalMeter.get();
            meter.setPin(pin);
            userMeterRepository.save(meter);

            response.put("success", true);
            response.put("message", "PIN updated successfully");
        } else {
            response.put("success", false);
            response.put("message", "Failed to update PIN: Meter not found");
        }

        return response;
    }
}
