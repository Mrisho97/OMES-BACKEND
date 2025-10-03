package com.omes.controller;

import com.omes.service.CheckRecieverService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")  // Allow from any origin like PHP header
public class CheckRecieverController {

    private final CheckRecieverService checkRecieverService;

    public CheckRecieverController(CheckRecieverService checkRecieverService) {
        this.checkRecieverService = checkRecieverService;
    }

    @PostMapping(value = "/checkReciever", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> checkReciever(@RequestBody Map<String, Object> payload) {
        Long receiverMeterNumber = payload.get("receivermeternumber") != null ?
                Long.valueOf(payload.get("receivermeternumber").toString()) : null;
        Integer tariffIndexSender = payload.get("tariffindexsender") != null ?
                Integer.valueOf(payload.get("tariffindexsender").toString()) : null;
        String meterTypeSender = payload.get("meter_type") != null ?
                payload.get("meter_type").toString() : null;

        return checkRecieverService.checkReceiver(receiverMeterNumber, tariffIndexSender, meterTypeSender);
    }
}
