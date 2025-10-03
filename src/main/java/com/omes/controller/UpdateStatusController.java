package com.omes.controller;

import com.omes.service.UpdateStatusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/")
@CrossOrigin(origins = "*")
public class UpdateStatusController {

    @Autowired
    private UpdateStatusService updateStatusService;

    @PostMapping("/updateStatusIntoTokenTable")
    public Map<String, Object> updateStatus(@RequestBody UpdateStatusRequest request) {
        return updateStatusService.updateStatus(
                request.getToken(),
                request.getMeternumber(),
                request.getUnits(),
                request.getStatus()
        );
    }
}

class UpdateStatusRequest {
    private String token;
    private Long meternumber;
    private Double units;
    private String status;

    // Getters & Setters
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Long getMeternumber() { return meternumber; }
    public void setMeternumber(Long meternumber) { this.meternumber = meternumber; }

    public Double getUnits() { return units; }
    public void setUnits(Double units) { this.units = units; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
