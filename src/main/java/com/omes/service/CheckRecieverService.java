package com.omes.service;

import com.omes.entity.UserMeter;
import com.omes.repository.UserMeterRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class CheckRecieverService {

    private final UserMeterRepository userMeterRepository;

    public CheckRecieverService(UserMeterRepository userMeterRepository) {
        this.userMeterRepository = userMeterRepository;
    }

    public Map<String, Object> checkReceiver(Long receiverMeterNumber, Integer tariffIndexSender, String meterTypeSender) {
        Map<String, Object> response = new HashMap<>();

        if (receiverMeterNumber == null || tariffIndexSender == null || meterTypeSender == null) {
            response.put("error", "Missing parameters.");
            return response;
        }

        try {
            Optional<UserMeter> receiverOpt = userMeterRepository.findById(receiverMeterNumber);

            if (receiverOpt.isEmpty()) {
                response.put("error", "Receiver meter not found.");
                return response;
            }

            UserMeter receiver = receiverOpt.get();

            Integer receiverTariffIndex = receiver.getTariffindex();
            String receiverMeterType = receiver.getMeterType();

            if (!meterTypeSender.equals(receiverMeterType)) {
                response.put("error", "Meter types are not equal.");
            } else if (!tariffIndexSender.equals(receiverTariffIndex)) {
                response.put("error", "Tariff indexes are not equal.");
            } else {
                response.put("SiteName", receiver.getSiteName());
                response.put("SitePhone", receiver.getSitePhone());
                response.put("tariffindex", receiverTariffIndex);
            }
        } catch (Exception e) {
            response.put("error", "Error: " + e.getMessage());
        }

        return response;
    }
}
