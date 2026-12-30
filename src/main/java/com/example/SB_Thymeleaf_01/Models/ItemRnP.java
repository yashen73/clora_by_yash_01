package com.example.SB_Thymeleaf_01.Models;

import com.example.SB_Thymeleaf_01.Enums.ItemAvailability;
import jakarta.persistence.*;
import org.hibernate.annotations.UuidGenerator;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.Instant;

@Entity
public class ItemRnP { //item int  and price

    @Id
    @GeneratedValue
    @UuidGenerator
    @Column(length = 36, updatable = false)
    private String id;

    @Column(updatable = false, unique = true, length = 16)
    private String sku;

    @Column(length = 8, precision = 10, scale = 2)
    private BigDecimal rowPrice;       // without discount

    @Column(length = 8, precision = 10, scale = 2)
    private BigDecimal discountPrecentage;

    @Column(length = 8, precision = 10, scale = 2)
    private BigDecimal latestDiscountAmount;   // discount  = rowPrice * discountPrecentage

    @Column(length = 8, precision = 10, scale = 2)
    private BigDecimal calculatedPrice;    // discount  = rowPrice - rowPrice * discountPrecentage

    @Column(updatable = true, length = 5)
    private int soldCount;

    @Column(updatable = true, length = 4)
    private int availableCount;

    @Column(length = 10)
    @Enumerated(EnumType.STRING)
    private ItemAvailability available;

    @Column(updatable = true, length = 5, precision = 10, scale = 2)
    private BigDecimal reviewRate;

    @Column(length=8)
    private int views;

    @Column(updatable = false)
    private Instant createAt;

    @Column(updatable = true)
    private Instant updatedAt;

    @Column
    private Boolean isActive;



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

    public BigDecimal getRowPrice() {
        return rowPrice;
    }

    public void setRowPrice(BigDecimal rowPrice) {
        this.rowPrice = rowPrice;
    }

    public BigDecimal getDiscountPrecentage() {
        return discountPrecentage;
    }

    public void setDiscountPrecentage(BigDecimal discountPrecentage) {
        this.discountPrecentage = discountPrecentage;
    }

    public BigDecimal getLatestDiscountAmount() {
        return latestDiscountAmount;
    }

    public void setLatestDiscountAmount(BigDecimal latestDiscountAmount) {
        this.latestDiscountAmount = latestDiscountAmount;
    }

    public BigDecimal getCalculatedPrice() {
        return calculatedPrice;
    }

    public void setCalculatedPrice(BigDecimal calculatedPrice) {
        this.calculatedPrice = calculatedPrice;
    }

    public int getSoldCount() {
        return soldCount;
    }

    public void setSoldCount(int soldCount) {
        this.soldCount = soldCount;
    }

    public int getAvailableCount() {
        return availableCount;
    }

    public void setAvailableCount(int availableCount) {
        this.availableCount = availableCount;
    }

    public ItemAvailability getavailable() {
        return available;
    }

    public void setavailable(ItemAvailability available) {
        this.available = available;
    }

    public BigDecimal getReviewRate() {
        return reviewRate;
    }

    public void setReviewRate(BigDecimal reviewRate) {
        this.reviewRate = reviewRate;
    }

    public int getViews() {
        return views;
    }

    public void setViews(int views) {
        this.views = views;
    }

    public Instant getCreateAt() {
        return createAt;
    }

    public void setCreateAt(Instant createAt) {
        this.createAt = createAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public Boolean getActive() {
        return isActive;
    }

    public void setActive(Boolean active) {
        isActive = active;
    }

    @Override
    public String toString() {
        return "ItemRnP{" +
                "id='" + id + '\'' +
                ", sku='" + sku + '\'' +
                ", rowPrice=" + rowPrice +
                ", discountPrecentage=" + discountPrecentage +
                ", latestDiscountAmount=" + latestDiscountAmount +
                ", calculatedPrice=" + calculatedPrice +
                ", soldCount=" + soldCount +
                ", availableCount=" + availableCount +
                ", available=" + available +
                ", reviewRate=" + reviewRate +
                ", views=" + views +
                ", createAt=" + createAt +
                ", updatedAt=" + updatedAt +
                ", isActive=" + isActive +
                '}';
    }
}

