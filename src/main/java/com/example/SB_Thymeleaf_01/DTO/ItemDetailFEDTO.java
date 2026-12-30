package com.example.SB_Thymeleaf_01.DTO;

import com.example.SB_Thymeleaf_01.Enums.Size;
import lombok.Data;
import lombok.experimental.UtilityClass;

import java.math.BigDecimal;
import java.util.List;

@Data
public class ItemDetailFEDTO {

    private String sku;
    private String name;
    private BigDecimal rowPrice;
    private BigDecimal discount;
    private BigDecimal discounPrice;
    private int soldCount;
    private BigDecimal rating;
    private int avaiblePCS;
    private String detImgName_01;
    private String detImgName_02;
    private List<Size> sizes;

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

    public BigDecimal getRowPrice() {
        return rowPrice;
    }

    public void setRowPrice(BigDecimal rowPrice) {
        this.rowPrice = rowPrice;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public void setDiscount(BigDecimal discount) {
        this.discount = discount;
    }

    public BigDecimal getDiscounPrice() {
        return discounPrice;
    }

    public void setDiscounPrice(BigDecimal discounPrice) {
        this.discounPrice = discounPrice;
    }

    public int getSoldCount() {
        return soldCount;
    }

    public void setSoldCount(int soldCount) {
        this.soldCount = soldCount;
    }

    public BigDecimal getRating() {
        return rating;
    }

    public void setRating(BigDecimal rating) {
        this.rating = rating;
    }

    public int getAvaiblePCS() {
        return avaiblePCS;
    }

    public void setAvaiblePCS(int avaiblePCS) {
        this.avaiblePCS = avaiblePCS;
    }

    public String getDetImgName_01() {
        return detImgName_01;
    }

    public void setDetImgName_01(String detImgName_01) {
        this.detImgName_01 = detImgName_01;
    }

    public String getDetImgName_02() {
        return detImgName_02;
    }

    public void setDetImgName_02(String detImgName_02) {
        this.detImgName_02 = detImgName_02;
    }

    public List<Size> getSizes() {
        return sizes;
    }

    public void setSizes(List<Size> sizes) {
        this.sizes = sizes;
    }

}


