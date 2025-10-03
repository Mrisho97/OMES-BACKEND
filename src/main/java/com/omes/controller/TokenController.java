package com.omes.controller;

import com.omes.entity.Token;
import com.omes.service.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("")
@CrossOrigin(origins = "*") // Allow Android app
public class TokenController {

    @Autowired
    private TokenService tokenService;

    @PostMapping("/addToken")
    public Map<String, Object> addToken(@RequestBody Map<String, Object> input) {
        Map<String, Object> response = new HashMap<>();

        // Validate required fields
        if (!input.containsKey("token") ||
            !input.containsKey("meternumber") ||
            !input.containsKey("meter_type") ||
            !input.containsKey("transactionphone") ||
            !input.containsKey("units") ||
            !input.containsKey("amount") ||
            !input.containsKey("status")) {

            response.put("error", "Missing required fields");
            return response;
        }

        try {
            String token = input.get("token").toString().trim();
            Long meternumber = Long.parseLong(input.get("meternumber").toString().trim());
            String meter_type = input.get("meter_type").toString().trim();
            String transactionphone = input.get("transactionphone").toString().trim();
            Double units = Double.parseDouble(input.get("units").toString());
            Integer amount = Integer.parseInt(input.get("amount").toString().split("\\.")[0]); // remove .0
            String status = input.get("status").toString().trim();

            if (token.isEmpty() || meter_type.isEmpty() || transactionphone.isEmpty() || status.isEmpty()) {
                response.put("error", "Invalid input data");
                return response;
            }

            Token t = new Token();
            t.setToken(token);
            t.setMeternumber(meternumber);
            t.setMeterType(meter_type);
            t.setTransactionphone(transactionphone);
            t.setUnits(units);
            t.setAmount(amount);
            t.setStatus(status);

            Token saved = tokenService.saveToken(t);

            response.put("message", "Data inserted successfully");
            response.put("tokenId", saved.getId());
            return response;

        } catch (Exception e) {
            response.put("error", "Database error: " + e.getMessage());
            return response;
        }
    }
}
