package com.example.SB_Thymeleaf_01.Service;

import com.example.SB_Thymeleaf_01.Converters.ItemConverterFE;
import com.example.SB_Thymeleaf_01.Converters.ItemDetailFEMapper;
import com.example.SB_Thymeleaf_01.DTO.ItemDetailFEDTO;
import com.example.SB_Thymeleaf_01.DTO.ItemThumbnailFEDTO;
import com.example.SB_Thymeleaf_01.Enums.ItemAvailability;
import com.example.SB_Thymeleaf_01.Models.Availableitems;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import com.example.SB_Thymeleaf_01.Models.ItemStock;
import com.example.SB_Thymeleaf_01.Repositories.AvailableItemsRepository;
import com.example.SB_Thymeleaf_01.Repositories.ItemRnPRepo;
import com.example.SB_Thymeleaf_01.Repositories.ItemStockRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.Instant;
import java.util.*;
import java.util.List;

@Service
public class ItemsService {
    @Autowired
    private AvailableItemsRepository availableItemsRepository;
    @Autowired
    private ItemRnPRepo itemRnPRepo;
    @Autowired
    private ItemStockRepo itemStockRepo;

    List<Availableitems> allAvailableItemsInRepo = new ArrayList<>();

    public List<ItemThumbnailFEDTO> showall() {
        System.out.println("ShowAll method in Items Service class is called ...");
        //This is to
        List<ItemThumbnailFEDTO> thumbnailList = new ArrayList<>();

        //List the parameters we need from DB
        List<ItemAvailability> availabilitList = new ArrayList<>(List.of(ItemAvailability.AVAILABLE, ItemAvailability.LOWSTOCK));
        List<Boolean> activity = new ArrayList<>(List.of(true));

        //fetching all Availble Items from AvaibleItems
        List<Availableitems> allAvailableItems = availableItemsRepository.findAllActiveThumbnailItems();
        //fetching all the availble items from Items Review and Prices
        List<ItemRnP> itemsReviewAndPrices = itemRnPRepo.findItemListWithIsActiveNAvailble(activity, availabilitList);


        for (Availableitems availableItem : allAvailableItems) {

            for(ItemRnP itemRnPdetail : itemsReviewAndPrices) {

                if(availableItem.getSku().equals(itemRnPdetail.getSku())) {
                    System.out.println("found matching : " + itemRnPdetail.getSku());
                    //Creating new Thumbnail item
                    ItemThumbnailFEDTO newThumbnailItem = ItemConverterFE.createThumbnailItem(availableItem, itemRnPdetail);
                    //adding item to thumbnail list
                    thumbnailList.add(newThumbnailItem);
                    //Removing item  from itemsReviewAndPrices
                    //itemsReviewAndPrices.remove(itemRnPdetail);
                }
            }
            //Removing item from allAvailableItems
            //allAvailableItems.remove(availableItem);
        }

        return thumbnailList;

    }

    public Availableitems showAnItem(Long Itemid){
        Optional<Availableitems> item = availableItemsRepository.findById(Itemid);
        try{
            return item.get();
        }catch (NoSuchElementException e){
            throw new RuntimeException("Not Found");
        }
    }

    public String SaveItem(Availableitems trendingItem, MultipartFile thumbnailImg, MultipartFile detailImg_1, MultipartFile detailImg_2) throws IOException {

        //Directory path
        //String thumbnailImgPath = "C:/Users/MCTech/Downloads/SB_Thymeleaf_01/SB_Thymeleaf_01/src/main/resources/static/images/product-thumbnails/";
        String thumbnailImgPath = "/storage/app/product_thumbnail_images/";
        //String detailImgPath = "C:/Users/MCTech/Downloads/SB_Thymeleaf_01/SB_Thymeleaf_01/src/main/resources/static/images/detail_images/";
        String detailImgPath = "/storage/app/detail_images/";


        File directoryForThumbnailImg = new File(thumbnailImgPath);
        File directoryForDetailImg = new File(detailImgPath);


        if(!directoryForDetailImg.exists()) {
            directoryForDetailImg.mkdir();
        }

        if(!directoryForThumbnailImg.exists()) {
            directoryForThumbnailImg.mkdir();
        }

        String extension = ".png";

        String newFileNameforDetailImg_01 = trendingItem.getItem_detail_img1_name() + extension;
        String newFileNameforDetailImg_02 = trendingItem.getItem_detail_img2_name() + extension;
        String newFileNameforThumbnailImg = trendingItem.getItem_thumbnailimg_name() + extension;

        File destinaionForDetailImg_01 = new File(detailImgPath+newFileNameforDetailImg_01);
        File destinationForDetailImg_02 = new File(detailImgPath+newFileNameforDetailImg_02);
        File destinationForThumbnailImg = new File(thumbnailImgPath+newFileNameforThumbnailImg);

        try{
            try{
                trendingItem.setIsActive(true);
                trendingItem.setCreatedAt(Instant.now());
                trendingItem.setUpdatedAt(Instant.now());

                availableItemsRepository.save(trendingItem);
            }catch (DataIntegrityViolationException e) {
                throw new DataIntegrityViolationException(e.getMessage());
            }

            detailImg_1.transferTo(destinaionForDetailImg_01);
            detailImg_2.transferTo(destinationForDetailImg_02);
            thumbnailImg.transferTo(destinationForThumbnailImg);
            System.out.println("\nAll Images and item details have been saved successfully in ItemsService class...");
            return "success";

        }catch (IOException e) {
            e.printStackTrace();
            throw new IOException("Can not write this data" + e.getMessage());
        }catch (IllegalStateException e){
            e.printStackTrace();
            throw new IllegalStateException("The multipart file has been moved or operation can not be performed" + e.getMessage());
        }catch (Exception e){
            e.printStackTrace();
            throw new RuntimeException("The multipart file has been moved or operation can not be performed" + e.getMessage());
        }
    }

    public ItemDetailFEDTO findDetailsForCustomer(String sku){
        Availableitems availableitemDetail = availableItemsRepository.findBySku(sku);
        ItemRnP itemRnP = itemRnPRepo.findBySku(sku);

        ItemDetailFEDTO itemDetailFEDTO = ItemDetailFEMapper.convertToItemDetailFEDTO(availableitemDetail, itemRnP);

        return itemDetailFEDTO;
    }

    @Transactional
    public void updatethedatabase(Availableitems item) {
        System.out.println("Item updating service class is called for"+item);
        try{
            Optional<Availableitems> item1 = availableItemsRepository.findById(Long.valueOf(item.getItem_id()));

                if(item1.isPresent()){
                    Availableitems existinItem = item1.get();
                    existinItem.setItem_name(item.getItem_name());
                    existinItem.setItem_thumbnailimg_name(item.getItem_thumbnailimg_name());
                    existinItem.setLowStockCount(item.getLowStockCount());
                    availableItemsRepository.save(existinItem);
            }
        }catch (DataAccessException e) {
            e.printStackTrace();
        }
    }

    public void deletefromdatabase(Availableitems item){
        try {
            availableItemsRepository.deleteById(Long.valueOf(item.getItem_id()));
        }catch(DataAccessException e) {
            e.printStackTrace();
        }
    }

    public ItemRnP saveItemRnPDetails(ItemRnP itemRnP) {
        itemRnPRepo.save(itemRnP);
        return itemRnP;
    }

    @Transactional
    public ResponseEntity<?> saveItemStock(ItemStock itemStock) {

        //Extract data
        BigDecimal discount = itemStock.getDiscountPrecentage();
        BigDecimal packsCount = new BigDecimal(itemStock.getNoOfPack());
        BigDecimal priceOfPack = itemStock.getPriceOfPack();
        //Calculating total amount
        BigDecimal discountPerPack = priceOfPack.multiply(discount).divide(new BigDecimal("100"));
        BigDecimal totalDiscount = discountPerPack.multiply(packsCount);
        BigDecimal totalAmount = packsCount.multiply(priceOfPack).subtract(totalDiscount);

        itemStock.setTotalStockPrice(totalAmount);
        itemStock.setCreatedAt(Instant.now());

        //Get Existing quantiyt of this item
        int existingQty = availableItemsRepository.getAvailableQty(itemStock.getSku());
        //Updating the new Exisiting quantity
        availableItemsRepository.updateTheQty(itemStock.getSku(),existingQty + itemStock.getItemPerPack() * itemStock.getNoOfPack());

        itemStockRepo.save(itemStock);
        return ResponseEntity.ok().body("saved");
    }

    public ResponseEntity<?> saveAvailbleItemsasDevops(List<Availableitems> list){
        for (Availableitems item : list) {
            item.setActive(true);
            item.setUpdatedAt(Instant.now());
            item.setCreatedAt(Instant.now());
            item.setQty(0);
            item.setThumbnail(true);

            availableItemsRepository.save(item);
        }
        return ResponseEntity.ok().body("saved");
    }

    public ResponseEntity<?> saveItemRnPDetailsasDevops(List<ItemRnP> list){
        for (ItemRnP item : list) {
            BigDecimal priceWithoutDiscount =  item.getRowPrice();
            BigDecimal discount = item.getDiscountPrecentage();

            BigDecimal discountAmount = priceWithoutDiscount
                    .multiply(discount)
                    .divide(new BigDecimal("100"));

            BigDecimal priceWithDiscount = priceWithoutDiscount.subtract(discountAmount);

            item.setLatestDiscountAmount(discountAmount);
            item.setCalculatedPrice(priceWithDiscount);
            item.setCreateAt(Instant.now());
            item.setUpdatedAt(Instant.now());
            item.setActive(true);

            itemRnPRepo.save(item);
        }
        return ResponseEntity.ok().body("saved");
    }

    public ResponseEntity<?> saveThumbnailImage(MultipartFile image) {
        //Directory path
        String thumbnailImgPath = "F:/CLORA/src/main/resources/static/images/product-thumbnails/";
        //String thumbnailImgPath = "/storage/app/product_thumbnail_images/";

        String extension = ".png";

        File directoryForThumbnailImg = new File(thumbnailImgPath);

        if(!directoryForThumbnailImg.exists()) {
            directoryForThumbnailImg.mkdir();
        }

        String imageName = image.getOriginalFilename();
        int dotIndex = imageName.lastIndexOf(".");
        String editName = imageName.substring(0, dotIndex);

        String newFileNameforThumbnailImg = editName + extension;

        File destinationForThumbnailImg = new File(thumbnailImgPath+newFileNameforThumbnailImg);

        try{
            image.transferTo(destinationForThumbnailImg);

            System.out.println(newFileNameforThumbnailImg + " : saved successfully...");
            return ResponseEntity.ok().body("saved");
        }
        catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }


    public ResponseEntity<?> saveDetailImage(MultipartFile image) {
        //Directory path
        String detailImgPath = "F:/CLORA/src/main/resources/static/images/detail_images/";
        //String detailImgPath = "/storage/app/detail_images/";

        String extension = ".png";

        File directoryForDetailImg = new File(detailImgPath);

        if(!directoryForDetailImg.exists()) {
            directoryForDetailImg.mkdir();
        }

        String imageName = image.getOriginalFilename();
        int dotIndex = imageName.lastIndexOf(".");
        String editName = imageName.substring(0, dotIndex);

        String newFileNameforDetailImg = editName + extension;

        File destinationForDetailImg = new File(detailImgPath + newFileNameforDetailImg);

        try{
            image.transferTo(destinationForDetailImg);

            System.out.println(newFileNameforDetailImg + " : saved successfully...");
            return ResponseEntity.ok().body("saved");
        }
        catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    public List<Availableitems> showItems() {
        return availableItemsRepository.findAll();
    }

    public List<ItemRnP> showItemRnP() {
        return itemRnPRepo.findAll();
    }

    public List<ItemStock> showStock() {
        return itemStockRepo.findAll();
    }
}