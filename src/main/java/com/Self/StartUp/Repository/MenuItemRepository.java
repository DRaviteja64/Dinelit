package com.Self.StartUp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.MenuItem;

@Repository
public interface MenuItemRepository extends JpaRepository<MenuItem, Long> {

    List<MenuItem> findAllByShop_ShopId(Long shopId);

    List<MenuItem> findAllByShop_ShopIdAndIsAvailableTrue(Long shopId);

    Optional<MenuItem> findByItemIdAndShop_ShopId(Long itemId, Long shopId);
    
   
    @Query("""
            SELECT m FROM MenuItem m
            WHERE m.shop.shopId = (
                SELECT q.shop.shopId FROM QrCode q
                WHERE q.qrToken = :qrToken
                AND q.isActive = true
            )
            AND m.category.categoryId = :categoryId
            AND m.isAvailable = true
        """)
        List<MenuItem> findAvailableMenuItems(
                @Param("qrToken") String qrToken,
                @Param("categoryId") Long categoryId);

}