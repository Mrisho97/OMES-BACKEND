package com.omes.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "otpmeter")
public class OTPMeter {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "phonenumber", length = 12)
    private String phoneNumber;

    @Column(name = "meternumber")
    private Long meterNumber;

    @Column(name = "otpcode", length = 10)
    private String otpCode;

    @Column(name = "createdtime")
    private LocalDateTime createdTime;

    @Column(name = "expirytime", insertable = false, updatable = false)
    private LocalDateTime expiryTime;

    // Getters and setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public Long getMeterNumber() { return meterNumber; }
    public void setMeterNumber(Long meterNumber) { this.meterNumber = meterNumber; }

    public String getOtpCode() { return otpCode; }
    public void setOtpCode(String otpCode) { this.otpCode = otpCode; }

    public LocalDateTime getCreatedTime() { return createdTime; }
    public void setCreatedTime(LocalDateTime createdTime) { this.createdTime = createdTime; }

    public LocalDateTime getExpiryTime() { return expiryTime; }
}
