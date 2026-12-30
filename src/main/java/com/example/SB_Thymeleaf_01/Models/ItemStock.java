package com.example.SB_Thymeleaf_01.Models;

import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class ItemStock {

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(length = 36, updatable = false)
    private String id;

    @Column(updatable = false, length = 16)
    private String sku;

    @Column(updatable = false, length = 5)
    private int noOfPack;

    @Column(length = 4, updatable = false)
    private int itemPerPack;    // items inside a pack

    @Column(length = 6, precision = 10, scale = 2)
    private BigDecimal priceOfPack;    //price of pack without discount

    @Column(length = 4, precision = 10, scale = 2)
    private BigDecimal discountPrecentage; // Discount we get from supplier

    @Column(length = 8, precision = 10, scale = 2)
    private BigDecimal totalStockPrice;    // Calculated price for whole stock discountPrecentage * priceOfPack * noOfPack

    @Column(length = 255)
    private String description;

    @Column(updatable = false)
    private Instant createdAt;


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public int getNoOfPack() {
        return noOfPack;
    }

    public void setNoOfPack(int noOfPack) {
        this.noOfPack = noOfPack;
    }

    public int getItemPerPack() {
        return itemPerPack;
    }

    public void setItemPerPack(int itemPerPack) {
        this.itemPerPack = itemPerPack;
    }

    public BigDecimal getPriceOfPack() {
        return priceOfPack;
    }

    public void setPriceOfPack(BigDecimal priceOfPack) {
        this.priceOfPack = priceOfPack;
    }

    public BigDecimal getDiscountPrecentage() {
        return discountPrecentage;
    }

    public void setDiscountPrecentage(BigDecimal discountPrecentage) {
        this.discountPrecentage = discountPrecentage;
    }

    public BigDecimal getTotalStockPrice() {
        return totalStockPrice;
    }

    public void setTotalStockPrice(BigDecimal totalStockPrice) {
        this.totalStockPrice = totalStockPrice;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "ItemStock{" +
                "id='" + id + '\'' +
                ", sku='" + sku + '\'' +
                ", noOfPack=" + noOfPack +
                ", itemPerPack=" + itemPerPack +
                ", priceOfPack=" + priceOfPack +
                ", discountPrecentage=" + discountPrecentage +
                ", totalStockPrice=" + totalStockPrice +
                ", description='" + description + '\'' +
                ", createdAt=" + createdAt +
                '}';
    }
}
