package com.omes.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "standbyservice")
public class StandbyService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "meternumber")
    private Long meterNumber;

    @Column(name = "wallet")
    private Integer wallet = 0;

    @Column(name = "standbyamount")
    private Integer standbyAmount = 0;

    @Column(name = "standbyunits", precision = 20, scale = 3)
    private BigDecimal standbyUnits = BigDecimal.valueOf(0.0);

    @Column(name = "status", length = 20)
    private String status = "sleep";

    // Getters and Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Long getMeterNumber() { return meterNumber; }
    public void setMeterNumber(Long meterNumber) { this.meterNumber = meterNumber; }

    public Integer getWallet() { return wallet; }
    public void setWallet(Integer wallet) { this.wallet = wallet; }

    public Integer getStandbyAmount() { return standbyAmount; }
    public void setStandbyAmount(Integer standbyAmount) { this.standbyAmount = standbyAmount; }

    public BigDecimal getStandbyUnits() { return standbyUnits; }
    public void setStandbyUnits(BigDecimal standbyUnits) { this.standbyUnits = standbyUnits; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
