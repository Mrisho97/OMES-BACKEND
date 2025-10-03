package com.omes.controller;

import com.omes.service.AddStandbyAmountAndUnitsService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class AddStandbyAmountAndUnitsController {

    private final AddStandbyAmountAndUnitsService standbyService;

    public AddStandbyAmountAndUnitsController(AddStandbyAmountAndUnitsService standbyService) {
        this.standbyService = standbyService;
    }

    @PostMapping(value = "/addStandbyAmountAndUnitsService", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> addStandbyAmountAndUnits(@RequestBody Map<String, Object> request) {

        Long meterNumber = request.get("meternumber") != null ? Long.valueOf(request.get("meternumber").toString()) : null;
        Double standbyUnits = request.get("standbyunits") != null ? Double.valueOf(request.get("standbyunits").toString()) : null;
        Integer standbyAmount = request.get("standbyamount") != null ? Integer.valueOf(request.get("standbyamount").toString()) : null;

        return standbyService.addStandbyAmountAndUnits(meterNumber, standbyUnits, standbyAmount);
    }
}
