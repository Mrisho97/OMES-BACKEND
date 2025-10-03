package com.omes.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tblMeterInfo") 
public class UserMeter {

    @Id
    private Long meterId;

    private String siteId;

    private String siteName;

    private String siteZone;

    private String region;

    private String location;

    private String siteIP;

    private String sitePhone;

    private String powerSource;

    private LocalDateTime installDate;

    private String engineer;

    private String contractor;

    private String meterSeal;

    private Boolean avr;

    private String powerHybrid;

    private String generatorType;

    private String vtlRegion;

    private String transformer;

    private LocalDateTime genServiceDate;

    private String runningHours;

    private Long oldMeterId;

    private String contact;

    private String customerName;

    private LocalDateTime createdAt;

    private LocalDateTime deletedAt;

    private LocalDateTime updatedAt;

    private Integer createdBy;

    private Integer deletedBy;

    private Integer updatedBy;

    private Double tanescoThreshold;

    private Double generatorThreshold;

    private Boolean notify;

    private String pin;

    private Integer tariffindex;

    @Column(name = "meter_type")
    private String meterType;
    
    public UserMeter() {
    	
    }

	public UserMeter(Long meterId, String siteId, String siteName, String siteZone, String region, String location,
			String siteIP, String sitePhone, String powerSource, LocalDateTime installDate, String engineer,
			String contractor, String meterSeal, Boolean avr, String powerHybrid, String generatorType,
			String vtlRegion, String transformer, LocalDateTime genServiceDate, String runningHours, Long oldMeterId,
			String contact, String customerName, LocalDateTime createdAt, LocalDateTime deletedAt,
			LocalDateTime updatedAt, Integer createdBy, Integer deletedBy, Integer updatedBy, Double tanescoThreshold,
			Double generatorThreshold, Boolean notify, String pin, Integer tariffindex, String meterType) {
		super();
		this.meterId = meterId;
		this.siteId = siteId;
		this.siteName = siteName;
		this.siteZone = siteZone;
		this.region = region;
		this.location = location;
		this.siteIP = siteIP;
		this.sitePhone = sitePhone;
		this.powerSource = powerSource;
		this.installDate = installDate;
		this.engineer = engineer;
		this.contractor = contractor;
		this.meterSeal = meterSeal;
		this.avr = avr;
		this.powerHybrid = powerHybrid;
		this.generatorType = generatorType;
		this.vtlRegion = vtlRegion;
		this.transformer = transformer;
		this.genServiceDate = genServiceDate;
		this.runningHours = runningHours;
		this.oldMeterId = oldMeterId;
		this.contact = contact;
		this.customerName = customerName;
		this.createdAt = createdAt;
		this.deletedAt = deletedAt;
		this.updatedAt = updatedAt;
		this.createdBy = createdBy;
		this.deletedBy = deletedBy;
		this.updatedBy = updatedBy;
		this.tanescoThreshold = tanescoThreshold;
		this.generatorThreshold = generatorThreshold;
		this.notify = notify;
		this.pin = pin;
		this.tariffindex = tariffindex;
		this.meterType = meterType;
	}

	public Long getMeterId() {
		return meterId;
	}

	public void setMeterId(Long meterId) {
		this.meterId = meterId;
	}

	public String getSiteId() {
		return siteId;
	}

	public void setSiteId(String siteId) {
		this.siteId = siteId;
	}

	public String getSiteName() {
		return siteName;
	}

	public void setSiteName(String siteName) {
		this.siteName = siteName;
	}

	public String getSiteZone() {
		return siteZone;
	}

	public void setSiteZone(String siteZone) {
		this.siteZone = siteZone;
	}

	public String getRegion() {
		return region;
	}

	public void setRegion(String region) {
		this.region = region;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getSiteIP() {
		return siteIP;
	}

	public void setSiteIP(String siteIP) {
		this.siteIP = siteIP;
	}

	public String getSitePhone() {
		return sitePhone;
	}

	public void setSitePhone(String sitePhone) {
		this.sitePhone = sitePhone;
	}

	public String getPowerSource() {
		return powerSource;
	}

	public void setPowerSource(String powerSource) {
		this.powerSource = powerSource;
	}

	public LocalDateTime getInstallDate() {
		return installDate;
	}

	public void setInstallDate(LocalDateTime installDate) {
		this.installDate = installDate;
	}

	public String getEngineer() {
		return engineer;
	}

	public void setEngineer(String engineer) {
		this.engineer = engineer;
	}

	public String getContractor() {
		return contractor;
	}

	public void setContractor(String contractor) {
		this.contractor = contractor;
	}

	public String getMeterSeal() {
		return meterSeal;
	}

	public void setMeterSeal(String meterSeal) {
		this.meterSeal = meterSeal;
	}

	public Boolean getAvr() {
		return avr;
	}

	public void setAvr(Boolean avr) {
		this.avr = avr;
	}

	public String getPowerHybrid() {
		return powerHybrid;
	}

	public void setPowerHybrid(String powerHybrid) {
		this.powerHybrid = powerHybrid;
	}

	public String getGeneratorType() {
		return generatorType;
	}

	public void setGeneratorType(String generatorType) {
		this.generatorType = generatorType;
	}

	public String getVtlRegion() {
		return vtlRegion;
	}

	public void setVtlRegion(String vtlRegion) {
		this.vtlRegion = vtlRegion;
	}

	public String getTransformer() {
		return transformer;
	}

	public void setTransformer(String transformer) {
		this.transformer = transformer;
	}

	public LocalDateTime getGenServiceDate() {
		return genServiceDate;
	}

	public void setGenServiceDate(LocalDateTime genServiceDate) {
		this.genServiceDate = genServiceDate;
	}

	public String getRunningHours() {
		return runningHours;
	}

	public void setRunningHours(String runningHours) {
		this.runningHours = runningHours;
	}

	public Long getOldMeterId() {
		return oldMeterId;
	}

	public void setOldMeterId(Long oldMeterId) {
		this.oldMeterId = oldMeterId;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	public LocalDateTime getDeletedAt() {
		return deletedAt;
	}

	public void setDeletedAt(LocalDateTime deletedAt) {
		this.deletedAt = deletedAt;
	}

	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	public Integer getCreatedBy() {
		return createdBy;
	}

	public void setCreatedBy(Integer createdBy) {
		this.createdBy = createdBy;
	}

	public Integer getDeletedBy() {
		return deletedBy;
	}

	public void setDeletedBy(Integer deletedBy) {
		this.deletedBy = deletedBy;
	}

	public Integer getUpdatedBy() {
		return updatedBy;
	}

	public void setUpdatedBy(Integer updatedBy) {
		this.updatedBy = updatedBy;
	}

	public Double getTanescoThreshold() {
		return tanescoThreshold;
	}

	public void setTanescoThreshold(Double tanescoThreshold) {
		this.tanescoThreshold = tanescoThreshold;
	}

	public Double getGeneratorThreshold() {
		return generatorThreshold;
	}

	public void setGeneratorThreshold(Double generatorThreshold) {
		this.generatorThreshold = generatorThreshold;
	}

	public Boolean getNotify() {
		return notify;
	}

	public void setNotify(Boolean notify) {
		this.notify = notify;
	}

	public String getPin() {
		return pin;
	}

	public void setPin(String pin) {
		this.pin = pin;
	}

	public Integer getTariffindex() {
		return tariffindex;
	}

	public void setTariffindex(Integer tariffindex) {
		this.tariffindex = tariffindex;
	}

	public String getMeterType() {
		return meterType;
	}

	public void setMeterType(String meterType) {
		this.meterType = meterType;
	}

    // Getters and Setters
    // (You can generate them using your IDE)
    
}
