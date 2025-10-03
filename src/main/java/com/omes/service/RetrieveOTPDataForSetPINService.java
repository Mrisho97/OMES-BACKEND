package com.omes.service;

import com.omes.entity.OTPMeter;
import com.omes.repository.OTPMeterRepository;
import org.springframework.stereotype.Service;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Service
public class RetrieveOTPDataForSetPINService {

    private final OTPMeterRepository otpMeterRepository;

    public RetrieveOTPDataForSetPINService(OTPMeterRepository otpMeterRepository) {
        this.otpMeterRepository = otpMeterRepository;
    }

    public Map<String, Object> retrieveOTPData(Long meterNumber, String phoneNumber) {
        Map<String, Object> response = new HashMap<>();

        if (meterNumber == null || phoneNumber == null || phoneNumber.isEmpty()) {
            response.put("error", "Missing required fields: meternumber or phone.");
            return response;
        }

        Optional<OTPMeter> otpOpt = otpMeterRepository.findByMeterNumberAndPhoneNumber(meterNumber, phoneNumber);

        if (otpOpt.isPresent()) {
            OTPMeter otp = otpOpt.get();
            response.put("otpcode", otp.getOtpCode());

            // Format expiry time as yyyy-MM-dd HH:mm:ss
            if (otp.getExpiryTime() != null) {
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedExpireTime = otp.getExpiryTime().format(formatter);
                response.put("expirytime", formattedExpireTime);
            } else {
                response.put("expirytime", null);
            }

        } else {
            response.put("error", "No OTP data found for this meter number and phone.");
        }

        return response;
    }
}
