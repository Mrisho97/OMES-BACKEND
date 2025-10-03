package com.omes.controller;

import com.omes.service.RetrieveOTPDataForSetPINService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class RetrieveOTPDataForSetPINController {

    private final RetrieveOTPDataForSetPINService otpService;

    public RetrieveOTPDataForSetPINController(RetrieveOTPDataForSetPINService otpService) {
        this.otpService = otpService;
    }

    @PostMapping(value = "/retrieveOTPDataForSetPIN", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> retrieveOTPDataForSetPIN(@RequestBody Map<String, Object> request) {
        Long meterNumber = request.get("meternumber") != null ? Long.valueOf(request.get("meternumber").toString()) : null;
        String phone = request.get("phone") != null ? request.get("phone").toString() : null;

        return otpService.retrieveOTPData(meterNumber, phone);
    }
}
