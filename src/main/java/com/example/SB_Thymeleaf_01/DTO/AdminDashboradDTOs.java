package com.example.SB_Thymeleaf_01.DTO;

import lombok.Data;
import org.springframework.security.web.savedrequest.SavedRequest;

import java.math.BigDecimal;
import java.time.Instant;

@Data
public class AdminDashboradDTOs {
    public static class ItemDTO{
        private String sku;
        private String name;
        private int quantity;
        private BigDecimal price;
        private int solcCount;

        public String getSku() {
            return sku;
        }

        public void setSku(String sku) {
            this.sku = sku;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getQuantity() {
            return quantity;
        }

        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public int getSolcCount() {
            return solcCount;
        }

        public void setSolcCount(int solcCount) {
            this.solcCount = solcCount;
        }
    }

    public static class ThumbnailDTO {
        private String sku;
        private String thumbnailName;
        private BigDecimal rowPrice;
        private BigDecimal discountPrecentage;
        private BigDecimal calculatedPrice;
        private BigDecimal reviews;
        private int views;

        public String getSku() {
            return sku;
        }

        public void setSku(String sku) {
            this.sku = sku;
        }

        public String getThumbnailName() {
            return thumbnailName;
        }

        public void setThumbnailName(String thumbnailName) {
            this.thumbnailName = thumbnailName;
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

        public BigDecimal getCalculatedPrice() {
            return calculatedPrice;
        }

        public void setCalculatedPrice(BigDecimal calculatedPrice) {
            this.calculatedPrice = calculatedPrice;
        }

        public BigDecimal getReviews() {
            return reviews;
        }

        public void setReviews(BigDecimal reviews) {
            this.reviews = reviews;
        }

        public int getViews() {
            return views;
        }

        public void setViews(int views) {
            this.views = views;
        }
    }

    public static class StockDTO {
        private String stockId;
        private String sku;
        private int unitsPerPack;
        private int units;
        private BigDecimal discountPrecentage;
        private BigDecimal price;
        private  BigDecimal discountPrice;
        private String description;
        private Instant createdAt;

        public String getStockId() {
            return stockId;
        }

        public void setStockId(String stockId) {
            this.stockId = stockId;
        }

        public String getSku() {
            return sku;
        }

        public void setSku(String sku) {
            this.sku = sku;
        }

        public int getUnitsPerPack() {
            return unitsPerPack;
        }

        public void setUnitsPerPack(int unitsPerPack) {
            this.unitsPerPack = unitsPerPack;
        }

        public int getUnits() {
            return units;
        }

        public void setUnits(int units) {
            this.units = units;
        }

        public BigDecimal getDiscountPrecentage() {
            return discountPrecentage;
        }

        public void setDiscountPrecentage(BigDecimal discountPrecentage) {
            this.discountPrecentage = discountPrecentage;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public BigDecimal getDiscountPrice() {
            return discountPrice;
        }

        public void setDiscountPrice(BigDecimal discountPrice) {
            this.discountPrice = discountPrice;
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
    }
}
