package com.example.SB_Thymeleaf_01.Repositories;

import com.example.SB_Thymeleaf_01.Models.Availableitems;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AvailableItemsRepository extends JpaRepository<Availableitems, Long> {

    List<Availableitems> findAll();

    @Query("SELECT c FROM Availableitems c WHERE c.isActive=true AND c.isThumbnail=true")
    List<Availableitems> findAllActiveThumbnailItems();

    @Query("SELECT c FROM Availableitems c WHERE c.sku =?1")
    Availableitems findBySku(String sku);

    @Query("""
            SELECT i.qty FROM Availableitems i
            WHERE i.sku= :sku
            """)
    Integer getAvailableQty(@Param("sku") String sku);

    @Modifying(clearAutomatically = true, flushAutomatically = true)
    @Query("""
            UPDATE Availableitems i
            SET i.qty= :qty
            WHERE i.sku = :sku
            """)
    int updateTheQty(@Param("sku") String sku, @Param("qty") int qty);

}

