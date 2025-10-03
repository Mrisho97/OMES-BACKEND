package com.omes.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tokentable")
public class Token {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String token;

    private Long meternumber;

    @Column(name = "meter_type")
    private String meterType;

    private String transactionphone;

    private Double units;

    private Integer amount;

    private String status = "later";

    private LocalDateTime transactiontime = LocalDateTime.now();

    private String transactionID;

    private LocalDateTime entertime;

    // Getters and Setters

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public Long getMeternumber() { return meternumber; }
    public void setMeternumber(Long meternumber) { this.meternumber = meternumber; }

    public String getMeterType() { return meterType; }
    public void setMeterType(String meterType) { this.meterType = meterType; }

    public String getTransactionphone() { return transactionphone; }
    public void setTransactionphone(String transactionphone) { this.transactionphone = transactionphone; }

    public Double getUnits() { return units; }
    public void setUnits(Double units) { this.units = units; }

    public Integer getAmount() { return amount; }
    public void setAmount(Integer amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getTransactiontime() { return transactiontime; }
    public void setTransactiontime(LocalDateTime transactiontime) { this.transactiontime = transactiontime; }

    public String getTransactionID() { return transactionID; }
    public void setTransactionID(String transactionID) { this.transactionID = transactionID; }

    public LocalDateTime getEntertime() { return entertime; }
    public void setEntertime(LocalDateTime entertime) { this.entertime = entertime; }
}
