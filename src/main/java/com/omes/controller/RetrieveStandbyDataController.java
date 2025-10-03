package com.omes.controller;

import com.omes.service.RetrieveStandbyDataService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*") // Allow all origins like PHP header
public class RetrieveStandbyDataController {

    private final RetrieveStandbyDataService standbyService;

    public RetrieveStandbyDataController(RetrieveStandbyDataService standbyService) {
        this.standbyService = standbyService;
    }

    @PostMapping("/retrieveStandbyData")
    public ResponseEntity<Map<String, Object>> retrieveStandbyData(@RequestBody Map<String, Object> payload) {
        // Extract parameters from JSON payload
        Long meterNumber = payload.get("meternumber") != null ? Long.valueOf(payload.get("meternumber").toString()) : null;
        Integer tariffIndex = payload.get("tariffindex") != null ? Integer.valueOf(payload.get("tariffindex").toString()) : null;

        // Call service
        Map<String, Object> response = standbyService.retrieveStandbyData(meterNumber, tariffIndex);

        // Return as ResponseEntity
        return ResponseEntity.ok(response);
    }
}
