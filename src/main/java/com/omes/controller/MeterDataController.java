package com.omes.controller;

import com.omes.service.MeterDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/meterData")
@CrossOrigin(origins = "*")
public class MeterDataController {

    @Autowired
    private MeterDataService meterDataService;

    @PostMapping
    public ResponseEntity<Map<String, Object>> getMeterData(@RequestBody Map<String, Object> request) {

        if (!request.containsKey("meternumber") || !request.containsKey("tariffindex")) {
            return ResponseEntity.badRequest().body(Map.of("error", "Missing parameters."));
        }

        Long meterNumber;
        Integer tariffIndex;

        try {
            meterNumber = Long.parseLong(request.get("meternumber").toString());
            tariffIndex = Integer.parseInt(request.get("tariffindex").toString());
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid parameter format."));
        }

        Map<String, Object> response = meterDataService.getMeterData(meterNumber, tariffIndex);
        return ResponseEntity.ok(response);
    }
}
