package com.example.SB_Thymeleaf_01.Repositories;

import com.example.SB_Thymeleaf_01.Enums.ItemAvailability;
import com.example.SB_Thymeleaf_01.Models.ItemRnP;
import com.stripe.model.Source;
import org.hibernate.sql.ast.tree.expression.Collation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

public interface ItemRnPRepo extends JpaRepository<ItemRnP, String> {

    @Query("""
            SELECT c FROM ItemRnP c WHERE c.isActive IN (:activity)  AND c.available IN (:statuses)
            """)
    List<ItemRnP> findItemListWithIsActiveNAvailble(@Param("activity") Collection<Boolean> activity, @Param("statuses") Collection<ItemAvailability> statuses);

    @Query(
        """
        SELECT c from ItemRnP c WHERE c.sku = :sku
        """)
    ItemRnP findBySku(@Param("sku") String sku);
}
