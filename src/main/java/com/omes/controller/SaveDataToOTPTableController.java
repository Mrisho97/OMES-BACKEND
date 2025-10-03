package com.omes.controller;

import com.omes.service.SaveDataToOTPTableService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class SaveDataToOTPTableController {

    private final SaveDataToOTPTableService saveDataToOTPTableService;

    public SaveDataToOTPTableController(SaveDataToOTPTableService saveDataToOTPTableService) {
        this.saveDataToOTPTableService = saveDataToOTPTableService;
    }

    @PostMapping("/saveDataToOTPTable")
    public ResponseEntity<Map<String, Object>> saveOTP(@RequestBody Map<String, String> request) {
        Long meterNumber = request.containsKey("meternumber") ? Long.valueOf(request.get("meternumber")) : null;
        String phone = request.get("phone");
        String otp = request.get("otp");

        Map<String, Object> response = saveDataToOTPTableService.saveOTP(meterNumber, phone, otp);
        return ResponseEntity.ok(response);
    }
}
