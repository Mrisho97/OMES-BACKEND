package com.omes.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class TblMeterDailyDataId implements Serializable {
    private Long serialNumber;
    private LocalDateTime dateTime;

    public TblMeterDailyDataId() {}
    public TblMeterDailyDataId(Long serialNumber, LocalDateTime dateTime) {
        this.serialNumber = serialNumber;
        this.dateTime = dateTime;
    }

    // equals and hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TblMeterDailyDataId)) return false;
        TblMeterDailyDataId that = (TblMeterDailyDataId) o;
        return serialNumber.equals(that.serialNumber) && dateTime.equals(that.dateTime);
    }

    @Override
    public int hashCode() {
        return serialNumber.hashCode() + dateTime.hashCode();
    }
}
