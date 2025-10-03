package com.omes.controller;

import com.omes.service.TokenRetrieverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/tokens")
@CrossOrigin(origins = "*")
public class TokenRetrieverController {

    @Autowired
    private TokenRetrieverService tokenService;

    @PostMapping
    public Map<String, Object> getTokens(@RequestBody Map<String, Object> payload) {
        Long meternumber = null;

        if (payload.containsKey("meternumber")) {
            try {
                meternumber = Long.valueOf(payload.get("meternumber").toString());
            } catch (NumberFormatException e) {
                // invalid number
                return Map.of("error", "Invalid meter number");
            }
        } else {
            return Map.of("error", "Missing meter number");
        }

        return tokenService.getTokens(meternumber);
    }
}
