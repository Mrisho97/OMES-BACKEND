package com.omes.controller;

import com.omes.entity.Token;
import com.omes.service.RetrieveLaterUnitsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*") // Allow Android app
public class RetrieveLaterUnitsController {

    @Autowired
    private RetrieveLaterUnitsService retrieveLaterUnitsService;

    @PostMapping("/retrieveLaterUnits")
    public Map<String, Object> retrieveLaterUnits(@RequestBody Map<String, String> body) {
        Map<String, Object> response = new HashMap<>();

        // === Validate request (like PHP isset()) ===
        if (!body.containsKey("token") || !body.containsKey("meternumber")) {
            response.put("error", "Token and MeterNumber are required.");
            return response;
        }

        String token = body.get("token").trim();
        Long meternumber;
        try {
            meternumber = Long.parseLong(body.get("meternumber").trim());
        } catch (NumberFormatException e) {
            response.put("error", "Invalid meter number format");
            return response;
        }

        try {
            Optional<Token> recordOpt = retrieveLaterUnitsService.findByTokenAndMeterNo(token, meternumber);

            if (recordOpt.isPresent()) {
                Token record = recordOpt.get();
                response.put("units", record.getUnits());
                response.put("status", record.getStatus());
                response.put("massage", "Data found successfully"); // same spelling as PHP
            } else {
                response.put("massage", "No data found");
            }
        } catch (Exception e) {
            response.put("error", "Database error: " + e.getMessage());
        }

        return response;
    }
}
