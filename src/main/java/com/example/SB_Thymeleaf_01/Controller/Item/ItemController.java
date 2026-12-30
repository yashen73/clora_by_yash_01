package com.example.SB_Thymeleaf_01.Controller.Item;

import com.example.SB_Thymeleaf_01.DTO.ItemThumbnailFEDTO;
import com.example.SB_Thymeleaf_01.Models.Availableitems;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import com.example.SB_Thymeleaf_01.Models.ItemStock;
import com.example.SB_Thymeleaf_01.Service.ItemsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.MediaType;

import java.net.http.HttpResponse;
import java.sql.SQLOutput;
import java.util.List;

@RestController
@RequestMapping("/item")
public class ItemController {

        @Autowired
        private ItemsService itemsService;

        //Save Trending items Send from JS
        @PostMapping("/addProductOnTrendingItems")
        public ResponseEntity<String> addProductOnTrendingItems(@RequestPart("addingDTO") Availableitems availbleItems,
                                                                @RequestParam("fileForThumbnailImg") MultipartFile thumbnailImg,
                                                                @RequestParam("fileForDetailImg1") MultipartFile detailimg1,
                                                                @RequestParam("fileForDetailImg2") MultipartFile detailimg2) {
            System.out.println("\n\n" + "<<<< ITEM CONTROLLER >>>> addProductOnTrendingItems is called..." + availbleItems + "\n" + thumbnailImg + "\n" + detailimg1 + "\n" + detailimg2);//Show the item sends from JS

            try{
                String ResponsToSave = itemsService.SaveItem(availbleItems, thumbnailImg, detailimg1, detailimg2);    //calling ItemsService.class to save items
                System.out.println("All images saved successfully....");
                return ResponseEntity.status(HttpStatus.CREATED).body(ResponsToSave);
            }catch (Exception e) {
                if(e instanceof DataIntegrityViolationException) {
                    return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
                } else {
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
                }
            }
        }

        @GetMapping("/showAllItems")
        public List<ItemThumbnailFEDTO> showAllItems(Model model){
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> ShowAllmes is called...");

            List<ItemThumbnailFEDTO> allItemsList = itemsService.showall();

            model.addAttribute("allItemsList", allItemsList);
            System.out.println("These are the items : "+allItemsList);

            return allItemsList;
        }

        @PostMapping("/addItemRnPDetails")
        public ResponseEntity<?> insertItemRnPDetails(@RequestBody ItemRnP itemRnP){
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> addItemRnPDetails is called...");

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName()) || !authentication.getName().contains("admin")) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
            }

                try {
                    itemsService.saveItemRnPDetails(itemRnP);
                    return ResponseEntity.status(HttpStatus.CREATED).body(itemRnP);
            }catch (Exception e) {
                return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
            }
        }

        @PostMapping("/addNewItemStock")
        public ResponseEntity<?> insertNewItemStock(@RequestBody ItemStock itemStock) {
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> addNewItemStock is called...");

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
            }

            try{
                itemsService.saveItemStock(itemStock);

                return ResponseEntity.status(HttpStatus.CREATED).body(itemStock);
            }catch(Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
            }
        }

        @PutMapping("/updateAnItem")
        public ResponseEntity<?> updateItem(@RequestBody Availableitems updatedItem){
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> updateItem is called...");

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
            }

            try{
                itemsService.updatethedatabase(updatedItem);
                return ResponseEntity.status(HttpStatus.OK).body(
                        itemsService.showAnItem(Long.valueOf(updatedItem.getItem_id()))
                );
            }catch (Exception e) {
               return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
            }
        }

        @DeleteMapping("/deleteAnItem")
        public ResponseEntity<?> deleteItem(@RequestBody Availableitems deletedItem){
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> deleteAnItem is called...");

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
            }

            itemsService.deletefromdatabase(deletedItem);
            try {
                itemsService.showAnItem(Long.valueOf(deletedItem.getItem_id()));
                return ResponseEntity
                        .status(HttpStatus.FOUND)
                        .body("Can not Delete");
            }catch (RuntimeException e){
                return  ResponseEntity.ok("Succefullyy");
            }
            //return serviceForItems.showAnItem(Long.valueOf(deletedItem.getItem_id()));
        }

        @GetMapping("/show_item_Details.Admin")
        public ResponseEntity<?> show_item_Details(){
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> show_item_Details is called...");

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
            }

            try{
                return ResponseEntity.ok(itemsService.showItems());
            }catch (DataAccessException e){
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
            }catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
            }
        }

        @GetMapping("/show_thumbnail_Details.Admin")
        public ResponseEntity<?> show_thumbnail_Details() {
            System.out.println("\n\n<<<< ITEM CONTROLLER >>>> show_thumbnail_Details is called...");

            Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
            if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
            }

            try {
                return ResponseEntity.status(HttpStatus.OK).body(itemsService.showItemRnP());
            } catch (DataAccessException e) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
            } catch (Exception e) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
            }
        }

    @GetMapping("/show_stock_Details.Admin")
    public ResponseEntity<?> show_stock_Details() {
        System.out.println("\n\n<<<< ITEM CONTROLLER >>>> show_stock_Details is called...");

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null || !authentication.isAuthenticated() || "anonymousUser".equals(authentication.getName())) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Sorry You are not Allowed to access this.");
        }

        try {
            return ResponseEntity.status(HttpStatus.OK).body(itemsService.showStock());
        } catch (DataAccessException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }
}

