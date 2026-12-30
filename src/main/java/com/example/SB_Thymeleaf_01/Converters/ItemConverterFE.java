package com.example.SB_Thymeleaf_01.Converters;

import com.example.SB_Thymeleaf_01.DTO.ItemThumbnailFEDTO;
import com.example.SB_Thymeleaf_01.Models.Availableitems;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ItemConverterFE {

    public static ItemThumbnailFEDTO createThumbnailItem(Availableitems availableItem, ItemRnP itemRnP) {
        //creating new thumbnail Items
        ItemThumbnailFEDTO newThumbnailItem =  new ItemThumbnailFEDTO();

        newThumbnailItem.setSku(availableItem.getSku());
        newThumbnailItem.setName(availableItem.getItem_name());
        newThumbnailItem.setThumbnailImgName(availableItem.getItem_thumbnailimg_name());
        newThumbnailItem.setPrice(itemRnP.getCalculatedPrice());
        newThumbnailItem.setDiscount(itemRnP.getDiscountPrecentage());
        newThumbnailItem.setSoldcount(itemRnP.getSoldCount());
        newThumbnailItem.setRating(itemRnP.getReviewRate());
        newThumbnailItem.setAvailablePcs(itemRnP.getAvailableCount());

        return newThumbnailItem;
    }
}
