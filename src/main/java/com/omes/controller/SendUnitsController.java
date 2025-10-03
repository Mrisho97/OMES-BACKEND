package com.omes.controller;

import com.omes.service.SendUnitsService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/sendUnits")
@CrossOrigin(origins = "*") // Allow all origins like your PHP headers
public class SendUnitsController {

    private final SendUnitsService sendUnitsService;

    public SendUnitsController(SendUnitsService sendUnitsService) {
        this.sendUnitsService = sendUnitsService;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> transferUnits(@RequestBody Map<String, Object> payload) {
        Map<String, Object> response = new HashMap<>();

        try {
            // Validate input
            if (!payload.containsKey("meternumbersender") ||
                !payload.containsKey("receivermeternumber") ||
                !payload.containsKey("unitstobeshifted")) {
                response.put("error", "Missing parameters.");
                return ResponseEntity.badRequest().body(response);
            }

            Long senderMeter = Long.valueOf(payload.get("meternumbersender").toString());
            Long receiverMeter = Long.valueOf(payload.get("receivermeternumber").toString());
            Double unitsToShift = Double.valueOf(payload.get("unitstobeshifted").toString());

            String resultMessage = sendUnitsService.transferUnits(senderMeter, receiverMeter, unitsToShift);

            if (resultMessage.startsWith("Successfully")) {
                response.put("success", true);
                response.put("message", resultMessage);
            } else {
                response.put("error", resultMessage);
            }

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("error", "Server error: " + e.getMessage());
            return ResponseEntity.internalServerError().body(response);
        }
    }
}
