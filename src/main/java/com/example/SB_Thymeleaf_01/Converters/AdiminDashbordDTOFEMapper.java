package com.example.SB_Thymeleaf_01.Converters;

import com.example.SB_Thymeleaf_01.DTO.AdminDashboradDTOs;
import com.example.SB_Thymeleaf_01.Models.Availableitems;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import com.example.SB_Thymeleaf_01.Models.ItemStock;
import lombok.experimental.UtilityClass;

import java.math.BigDecimal;

@UtilityClass
public class AdiminDashbordDTOFEMapper {

    public static AdminDashboradDTOs.ItemDTO toItem(Availableitems item, ItemRnP itemRnP) {
        AdminDashboradDTOs.ItemDTO createdItem = new AdminDashboradDTOs.ItemDTO();

        createdItem.setSku(item.getSku());
        createdItem.setName(item.getItem_name());
        createdItem.setQuantity(item.getQty());
        createdItem.setPrice(itemRnP.getCalculatedPrice());
        createdItem.setSolcCount(itemRnP.getSoldCount());

        return createdItem;
    }

    public static  AdminDashboradDTOs.ThumbnailDTO toThumbnail(Availableitems item, ItemRnP thumb) {
        AdminDashboradDTOs.ThumbnailDTO createdThumb =  new AdminDashboradDTOs.ThumbnailDTO();

        createdThumb.setSku(thumb.getSku());
        createdThumb.setThumbnailName(item.getItem_name());
        createdThumb.setRowPrice(thumb.getRowPrice());
        createdThumb.setDiscountPrecentage(thumb.getDiscountPrecentage());
        createdThumb.setCalculatedPrice(thumb.getCalculatedPrice());
        createdThumb.setReviews(thumb.getReviewRate());
        createdThumb.setViews(thumb.getViews());

        return createdThumb;
    }

    public static AdminDashboradDTOs.StockDTO toStock(ItemStock stock) {
        AdminDashboradDTOs.StockDTO createdStock = new AdminDashboradDTOs.StockDTO();

        BigDecimal discountedPrice = stock.getTotalStockPrice()
                .subtract(stock.getTotalStockPrice()
                        .multiply(stock.getDiscountPrecentage())
                        .divide(new BigDecimal("100")));

        createdStock.setStockId(stock.getId());
        createdStock.setSku(stock.getSku());
        createdStock.setUnitsPerPack(stock.getItemPerPack());
        createdStock.setUnits(stock.getNoOfPack());
        createdStock.setDiscountPrecentage(stock.getDiscountPrecentage());
        createdStock.setPrice(stock.getTotalStockPrice());
        createdStock.setDiscountPrice(discountedPrice);
        createdStock.setDescription(stock.getDescription());
        createdStock.setCreatedAt(stock.getCreatedAt());

        return createdStock;
    }
}
