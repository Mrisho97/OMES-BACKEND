package com.omes.controller;

import com.omes.entity.Token;
import com.omes.service.TokenRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*") // allow Android or any client
public class TokenRecordController {

    @Autowired
    private TokenRecordService tokenRecordService;

    @PostMapping("/saveDataIntoTokenTableDirect")
    public Map<String, Object> recordToken(@RequestBody Token token) {
        Map<String, Object> response = new HashMap<>();

        // 1️⃣ Validate required fields
        if (token.getToken() == null || token.getToken().isEmpty() ||
            token.getMeternumber() == null ||
            token.getMeterType() == null || token.getMeterType().isEmpty() ||
            token.getTransactionphone() == null || token.getTransactionphone().isEmpty() ||
            token.getUnits() == null ||
            token.getAmount() == null ||
            token.getStatus() == null || token.getStatus().isEmpty()) {

            response.put("error", "Missing or invalid required fields");
            return response;
        }

        try {
            String result = tokenRecordService.saveTokenAndUpdateMeter(token);
            response.put("success", result);
        } catch (Exception e) {
            response.put("error", e.getMessage());
        }

        return response;
    }
}
