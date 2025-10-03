package com.omes.controller;

import com.omes.entity.UserMeter;
import com.omes.service.UserMeterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")  // Allow your Android app to access ...."http://192.168.215.238:8080" for only my app
public class UserMeterController {

    @Autowired
    private UserMeterService userMeterService;

    @PostMapping("/getMeterInfo")
    public ResponseEntity<Map<String, Object>> getMeterInfo(@RequestBody Map<String, String> body) {

        Map<String, Object> response = new HashMap<>();
        String meterNumberStr = body.get("meterNumber");

        if (meterNumberStr == null || meterNumberStr.isEmpty()) {
            response.put("error", "Missing meter number");
            return ResponseEntity.badRequest().body(response);
        }

        Long meterNumber;
        try {
            meterNumber = Long.parseLong(meterNumberStr);
        } catch (NumberFormatException e) {
            response.put("error", "Invalid meter number format");
            return ResponseEntity.badRequest().body(response);
        }

        Optional<UserMeter> meterOpt = userMeterService.getMeterById(meterNumber);

        if (!meterOpt.isPresent()) {
            response.put("error", "No data found for the provided meter number.");
            return ResponseEntity.ok(response);
        }

        UserMeter meter = meterOpt.get();

        response.put("MeterID", meter.getMeterId());
        response.put("tariffindex", meter.getTariffindex());
        response.put("CustomerName", meter.getCustomerName());
        response.put("SitePhone", meter.getSitePhone());
        response.put("meter_type", meter.getMeterType());
        response.put("pin", meter.getPin());

        return ResponseEntity.ok(response);
    }
}
