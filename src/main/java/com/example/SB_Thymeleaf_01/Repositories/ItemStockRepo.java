package com.example.SB_Thymeleaf_01.Repositories;

import com.example.SB_Thymeleaf_01.Models.ItemStock;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemStockRepo  extends JpaRepository<ItemStock, String> {
}
