package com.omes.controller;

import com.omes.service.AddWalletService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*") 
public class AddWalletController {

    private final AddWalletService addWalletService;

    public AddWalletController(AddWalletService addWalletService) {
        this.addWalletService = addWalletService;
    }

    @PostMapping(value = "/addWallet", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String, Object> addWallet(@RequestBody Map<String, Object> payload) {
        Long meterNumber = payload.get("meternumber") != null ? Long.valueOf(payload.get("meternumber").toString()) : null;
        Integer wallet = payload.get("wallet") != null ? Integer.valueOf(payload.get("wallet").toString()) : null;

        return addWalletService.updateWallet(meterNumber, wallet);
    }
}
