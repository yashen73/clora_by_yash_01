package com.example.SB_Thymeleaf_01.Converters;

import com.example.SB_Thymeleaf_01.DTO.ItemDetailFEDTO;
import com.example.SB_Thymeleaf_01.Enums.Size;
import com.example.SB_Thymeleaf_01.Models.Availableitems;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import lombok.experimental.UtilityClass;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ItemDetailFEMapper {

    public static ItemDetailFEDTO convertToItemDetailFEDTO(Availableitems availableitem, ItemRnP itemRnP){
        ItemDetailFEDTO itemDetailFEDTO = new ItemDetailFEDTO();


        itemDetailFEDTO.setSku(availableitem.getSku());
        itemDetailFEDTO.setName(availableitem.getItem_name());
        itemDetailFEDTO.setRowPrice(itemRnP.getRowPrice());
        itemDetailFEDTO.setDiscount(itemRnP.getDiscountPrecentage());
        itemDetailFEDTO.setDiscounPrice(itemRnP.getCalculatedPrice());
        itemDetailFEDTO.setRating(itemRnP.getReviewRate());
        itemDetailFEDTO.setSoldCount(itemRnP.getSoldCount());

        itemDetailFEDTO.setDetImgName_01(availableitem.getItem_detail_img1_name());
        itemDetailFEDTO.setDetImgName_02(availableitem.getItem_detail_img2_name());

        List<Size> sizes = new ArrayList<>(List.of(Size.SMALL, Size.MEDIUM, Size.LARGE, Size.XL, Size.XXL, Size.XXXL));
        itemDetailFEDTO.setSizes(sizes);

        return itemDetailFEDTO;
    }
}
