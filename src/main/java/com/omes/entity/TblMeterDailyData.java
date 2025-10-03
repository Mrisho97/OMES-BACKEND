package com.omes.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tblMeterDailyData")
@IdClass(TblMeterDailyDataId.class)
public class TblMeterDailyData {

    @Id
    @Column(name = "SerialNumber")
    private Long serialNumber;

    @Id
    @Column(name = "DateTime")
    private LocalDateTime dateTime;

    @Column(name = "EnergyTotal")
    private Double energyTotal;

    @Column(name = "EnergyMain")
    private Double energyMain;

    @Column(name = "EnergyGenset")
    private Double energyGenset;

    @Column(name = "MeterAlarms", length = 18)
    private String meterAlarms;

    @Column(name = "MeterPowerLoss")
    private Integer meterPowerLoss;

    // Getters & Setters
    public Long getSerialNumber() { return serialNumber; }
    public void setSerialNumber(Long serialNumber) { this.serialNumber = serialNumber; }
    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }
    public Double getEnergyTotal() { return energyTotal; }
    public void setEnergyTotal(Double energyTotal) { this.energyTotal = energyTotal; }
    public Double getEnergyMain() { return energyMain; }
    public void setEnergyMain(Double energyMain) { this.energyMain = energyMain; }
    public Double getEnergyGenset() { return energyGenset; }
    public void setEnergyGenset(Double energyGenset) { this.energyGenset = energyGenset; }
    public String getMeterAlarms() { return meterAlarms; }
    public void setMeterAlarms(String meterAlarms) { this.meterAlarms = meterAlarms; }
    public Integer getMeterPowerLoss() { return meterPowerLoss; }
    public void setMeterPowerLoss(Integer meterPowerLoss) { this.meterPowerLoss = meterPowerLoss; }
}
