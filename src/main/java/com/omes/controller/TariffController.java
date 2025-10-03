package com.omes.controller;

import com.omes.entity.Tariff;
import com.omes.service.TariffService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")  // Allow cross-origin for Android app
public class TariffController {

    @Autowired
    private TariffService tariffService;

    @PostMapping("/getTariff")
    public Map<String, Object> getTariff(@RequestBody Map<String, String> body) {
        Map<String, Object> response = new HashMap<>();

        if (!body.containsKey("tariffindex") || body.get("tariffindex").isEmpty()) {
            response.put("error", "Missing tariff index");
            return response;
        }

        Integer tariffIndex;
        try {
            tariffIndex = Integer.parseInt(body.get("tariffindex").trim());
        } catch (NumberFormatException e) {
            response.put("error", "Invalid tariff index format");
            return response;
        }

        return tariffService.getTariffByIndex(tariffIndex)
                .map(tariff -> {
                    response.put("index_type", tariff.getIndexType());
                    response.put("price", tariff.getPrice());
                    return response;
                })
                .orElseGet(() -> {
                    response.put("error", "No data found for the provided tariff index");
                    return response;
                });
    }
}
