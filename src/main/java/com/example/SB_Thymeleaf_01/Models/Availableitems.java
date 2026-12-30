package com.example.SB_Thymeleaf_01.Models;

import jakarta.persistence.*;
import lombok.extern.slf4j.XSlf4j;

import java.time.Instant;

@Entity
public class Availableitems {

    @Id
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    private int item_id;

    @Column(updatable = false, length = 16, unique = true)
    private String sku;

    @Column(updatable = true)
    private String item_name;

    @Column(updatable = false, length = 16)
    private String brand_item_id;

    @Column(length = 16, unique = true)
    private String item_thumbnailimg_name;

    @Column(length = 16, unique = true)
    private String item_detail_img1_name;

    @Column(length = 16, unique = true)
    private String item_detail_img2_name;

    @Column(length = 10, updatable = true)
    private int lowStockCount;

    @Column(length = 5, updatable = true)
    private int qty;

    @Column
    private boolean isActive;

    @Column(updatable = false)
    private Instant createdAt;

    @Column( updatable = true)
    private Instant updatedAt;

    @Column
    private boolean isThumbnail;


    public int getItem_id() {
        return item_id;
    }

    public void setItem_id(int item_id) {
        this.item_id = item_id;
    }

    public String getSku() {
        return sku;
    }

    public void setSku(String sku) {
        this.sku = sku;
    }

    public String getItem_name() {
        return item_name;
    }

    public void setItem_name(String item_name) {
        this.item_name = item_name;
    }

    public String getBrand_item_id() {
        return brand_item_id;
    }

    public void setBrand_item_id(String brand_item_id) {
        this.brand_item_id = brand_item_id;
    }

    public String getItem_thumbnailimg_name() {
        return item_thumbnailimg_name;
    }

    public void setItem_thumbnailimg_name(String item_thumbnailimg_name) {
        this.item_thumbnailimg_name = item_thumbnailimg_name;
    }

    public String getItem_detail_img1_name() {
        return item_detail_img1_name;
    }

    public void setItem_detail_img1_name(String item_detail_img1_name) {
        this.item_detail_img1_name = item_detail_img1_name;
    }

    public String getItem_detail_img2_name() {
        return item_detail_img2_name;
    }

    public void setItem_detail_img2_name(String item_detail_img2_name) {
        this.item_detail_img2_name = item_detail_img2_name;
    }

    public int getLowStockCount() {
        return lowStockCount;
    }

    public void setLowStockCount(int lowStockCount) {
        this.lowStockCount = lowStockCount;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setIsActive(boolean active) {
        isActive = active;
    }

    public boolean isThumbnail() {
        return isThumbnail;
    }

    public void setThumbnail(boolean thumbnail) {
        isThumbnail = thumbnail;
    }

    public void setActive(boolean active) {
        isActive = active;
    }

    public int getQty() {
        return qty;
    }

    public void setQty(int qty) {
        this.qty = qty;
    }

    @Override
    public String toString() {
        return "Availableitems{" +
                "item_id=" + item_id +
                ", sku='" + sku + '\'' +
                ", item_name='" + item_name + '\'' +
                ", brand_item_id='" + brand_item_id + '\'' +
                ", item_thumbnailimg_name='" + item_thumbnailimg_name + '\'' +
                ", item_detail_img1_name='" + item_detail_img1_name + '\'' +
                ", item_detail_img2_name='" + item_detail_img2_name + '\'' +
                ", lowStockCount=" + lowStockCount +
                ", isActive=" + isActive +
                ", createdAt=" + createdAt +
                ", updatedAt=" + updatedAt +
                '}';
    }
}
