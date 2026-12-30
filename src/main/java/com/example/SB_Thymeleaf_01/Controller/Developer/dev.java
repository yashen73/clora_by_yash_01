package com.example.SB_Thymeleaf_01.Controller.Developer;

import com.example.SB_Thymeleaf_01.Models.Availableitems;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import com.example.SB_Thymeleaf_01.Models.ItemStock;
import com.example.SB_Thymeleaf_01.Service.ItemsService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/dev")
public class dev {

    @Autowired
    private ItemsService itemsService;

    @GetMapping("/seeCSRF")
    public CsrfToken seeCSRF(HttpServletRequest request) {
        System.out.println("\n\n" + "<<<< DEV CONTROLLER >>>> seeCSRF is called...");//Show the item sends from JS

        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/item/addProductsasDevops")
    public ResponseEntity<?> addProductsasDevops(@RequestBody List<Availableitems> list) {
        System.out.println("\n\n" + "<<<< DEV CONTROLLER >>>> addProductOnTrendingItems is called...");//Show the item sends from JS

        try {
            itemsService.saveAvailbleItemsasDevops(list);

            return ResponseEntity.status(HttpStatus.CREATED).body(list);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/item/addItemRnPDetailsAsDevops")
    public ResponseEntity<?> addItemRnPDetailsAsDevops(@RequestBody List<ItemRnP> list) {
        System.out.println("\n\n" + "<<<< DEV CONTROLLER >>>> addItemRnPDetailsAsDevops is called...");

        try {
            itemsService.saveItemRnPDetailsasDevops(list);
            return ResponseEntity.status(HttpStatus.CREATED).body(list);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
    }

    @PostMapping("/item/addImagesForThumbnailAsDevops")
    public ResponseEntity<?> addImagesForThumbnailAsDevops(@RequestParam("images") List<MultipartFile> images) {
        System.out.println("\n\n" + "<<<< DEV CONTROLLER >>>> addImagesForThumbnailAsDevops is called...");

        try {
            for (MultipartFile image : images) {
                itemsService.saveThumbnailImage(image);
            }

            return ResponseEntity.status(HttpStatus.OK).body("Saved All");
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping("/item/addImagesForDetailsAsDevop")
    public ResponseEntity<?> addImagesForDetailsAsDevop(@RequestParam("images") List<MultipartFile> images) {
        System.out.println("\n\n"+ "<<<< DEV CONTROLLER >>>> addImagesForDetailsAsDevops is called...");

                try{
                    for (MultipartFile image : images) {
                        itemsService.saveDetailImage(image);
            }

            return ResponseEntity.status(HttpStatus.OK).body("Saved All");
        }catch (Exception e) {
            return ResponseEntity.internalServerError().body(e.getMessage());
        }
    }

    @PostMapping({"/item/addingStockAsDevops"})
    public ResponseEntity<?> addingStockAsDevops(@RequestBody List<ItemStock> itemStocks) {
        System.out.println("\n\n"+ "<<<< DEV CONTROLLER >>>> addingStockAsDevops is called...");

        try{
            for(ItemStock line : itemStocks) {
                itemsService.saveItemStock(line);
            }

            return ResponseEntity.status(HttpStatus.CREATED).body(itemStocks);
        }catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e);
        }
    }
}
