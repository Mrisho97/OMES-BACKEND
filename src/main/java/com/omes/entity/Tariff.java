package com.omes.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "tariffs")
public class Tariff {

    @Id
    @Column(name = "Tariffindex")
    private Integer tariffIndex;

    @Column(name = "index_type", nullable = false, length = 10)
    private String indexType;

    @Column(name = "price", nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    public Tariff() {
    }

    public Tariff(Integer tariffIndex, String indexType, BigDecimal price) {
        this.tariffIndex = tariffIndex;
        this.indexType = indexType;
        this.price = price;
    }

    public Integer getTariffIndex() {
        return tariffIndex;
    }

    public void setTariffIndex(Integer tariffIndex) {
        this.tariffIndex = tariffIndex;
    }

    public String getIndexType() {
        return indexType;
    }

    public void setIndexType(String indexType) {
        this.indexType = indexType;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}
