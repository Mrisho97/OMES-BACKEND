package com.omes.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "MeterMonitor")
public class MeterMonitor {

    @Id
    @Column(name = "MeterID")
    private Long meterID;

    @Column(name = "CurrentTanescoCutoffReading")
    private Double currentTanescoCutoffReading;

    @Column(name = "CurrentLastTanescoCutoffReading")
    private Double currentLastTanescoCutoffReading;

    @Column(name = "CurrentGenCutoffReading")
    private Double currentGenCutoffReading;

    @Column(name = "CurrentLastGenCutoffReading")
    private Double currentLastGenCutoffReading;

    @Column(name = "TanescoSmsStatus")
    private Boolean tanescoSmsStatus;

    @Column(name = "GenSmsStatus")
    private Boolean genSmsStatus;

    @Column(name = "MeterStatus")
    private String meterStatus;

    @Column(name = "CustomerName")
    private String customerName;

    @Column(name = "CustomerPhone")
    private String customerPhone;

    // Getters & Setters
    public Long getMeterID() { return meterID; }
    public void setMeterID(Long meterID) { this.meterID = meterID; }

    public Double getCurrentTanescoCutoffReading() { return currentTanescoCutoffReading; }
    public void setCurrentTanescoCutoffReading(Double currentTanescoCutoffReading) { this.currentTanescoCutoffReading = currentTanescoCutoffReading; }

    public Double getCurrentLastTanescoCutoffReading() { return currentLastTanescoCutoffReading; }
    public void setCurrentLastTanescoCutoffReading(Double currentLastTanescoCutoffReading) { this.currentLastTanescoCutoffReading = currentLastTanescoCutoffReading; }

    public Double getCurrentGenCutoffReading() { return currentGenCutoffReading; }
    public void setCurrentGenCutoffReading(Double currentGenCutoffReading) { this.currentGenCutoffReading = currentGenCutoffReading; }

    public Double getCurrentLastGenCutoffReading() { return currentLastGenCutoffReading; }
    public void setCurrentLastGenCutoffReading(Double currentLastGenCutoffReading) { this.currentLastGenCutoffReading = currentLastGenCutoffReading; }

    public Boolean getTanescoSmsStatus() { return tanescoSmsStatus; }
    public void setTanescoSmsStatus(Boolean tanescoSmsStatus) { this.tanescoSmsStatus = tanescoSmsStatus; }

    public Boolean getGenSmsStatus() { return genSmsStatus; }
    public void setGenSmsStatus(Boolean genSmsStatus) { this.genSmsStatus = genSmsStatus; }

    public String getMeterStatus() { return meterStatus; }
    public void setMeterStatus(String meterStatus) { this.meterStatus = meterStatus; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getCustomerPhone() { return customerPhone; }
    public void setCustomerPhone(String customerPhone) { this.customerPhone = customerPhone; }
}
