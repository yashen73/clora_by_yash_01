package com.example.SB_Thymeleaf_01.DTO;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ItemThumbnailFEDTO {

    private String sku;
    private String name;
    private BigDecimal price;
    private BigDecimal discount;
    private int soldcount;
    private BigDecimal rating;
    private String thumbnailImgName;
    private int availablePcs;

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

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public int getSoldcount() {
        return soldcount;
    }

    public void setSoldcount(int soldcount) {
        this.soldcount = soldcount;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public String getThumbnailImgName() {
        return thumbnailImgName;
    }

    public void setThumbnailImgName(String thumbnailImgName) {
        this.thumbnailImgName = thumbnailImgName;
    }

    public int getAvailablePcs() {
        return availablePcs;
    }

    public void setAvailablePcs(int availablePcs) {
        this.availablePcs = availablePcs;
    }

    @Override
    public String toString() {
        return "ItemThumbnailFEDTO{" +
                "sku='" + sku + '\'' +
                ", name='" + name + '\'' +
                ", price='" + price + '\'' +
                ", discount=" + discount +
                ", soldcount=" + soldcount +
                ", rating=" + rating +
                ", thumbnailImgName='" + thumbnailImgName + '\'' +
                '}';
    }
}
