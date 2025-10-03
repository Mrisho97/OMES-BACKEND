package com.omes.service;

import com.omes.entity.OTPMeter;
import com.omes.repository.OTPMeterRepository;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class SaveDataToOTPTableService {

    private final OTPMeterRepository otpMeterRepository;

    public SaveDataToOTPTableService(OTPMeterRepository otpMeterRepository) {
        this.otpMeterRepository = otpMeterRepository;
    }

    public Map<String, Object> saveOTP(Long meterNumber, String phoneNumber, String otpCode) {
        Map<String, Object> response = new HashMap<>();
        try {
            OTPMeter otpMeter = otpMeterRepository
                    .findByMeterNumberAndPhoneNumber(meterNumber, phoneNumber)
                    .orElse(new OTPMeter());

            otpMeter.setMeterNumber(meterNumber);
            otpMeter.setPhoneNumber(phoneNumber);
            otpMeter.setOtpCode(otpCode);

            otpMeterRepository.save(otpMeter);  // single save operation

            response.put("success", "OTP saved successfully.");
        } catch (Exception e) {
            response.put("error", e.getMessage());
        }
        return response;
    }

}
