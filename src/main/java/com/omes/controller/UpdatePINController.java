package com.omes.controller;

import com.omes.service.UpdatePINService;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*") 
public class UpdatePINController {

    private final UpdatePINService updatePINService;

    public UpdatePINController(UpdatePINService updatePINService) {
        this.updatePINService = updatePINService;
    }

    @PostMapping("/updatePIN")
    public Map<String, Object> updatePIN(@RequestBody Map<String, String> request) {
        Long meterNumber = null;
        try {
            meterNumber = Long.parseLong(request.get("meternumber"));
        } catch (NumberFormatException ignored) {}

        String pin = request.get("pin");

        // Returns the same JSON as your PHP API
        return updatePINService.updatePIN(meterNumber, pin);
    }
}
