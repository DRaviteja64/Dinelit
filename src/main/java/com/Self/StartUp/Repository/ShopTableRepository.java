package com.Self.StartUp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.ShopTable;

@Repository
public interface ShopTableRepository extends JpaRepository<ShopTable, Long> {
    
    Optional<ShopTable> findByTableId(Long id);

    @Query("""
    	    SELECT COUNT(t) > 0 
    	    FROM ShopTable t 
    	    WHERE t.shop.shopId = :shopId 
    	      AND LOWER(t.tableNumber) = LOWER(:tableNumber) 
    	      AND t.tableId <> :tableId
    	""")
    	boolean isTableNameTaken(
    	    @Param("shopId") Long shopId,
    	    @Param("tableNumber") String tableNumber,
    	    @Param("tableId") Long tableId
    	);

    List<ShopTable> findAllByShop_ShopId(Long shopId);

    @Query("""
    	    SELECT COUNT(t) > 0
    	    FROM ShopTable t
    	    WHERE t.shop.shopId = :shopId
    	      AND LOWER(t.tableNumber) = LOWER(:tableNumber)
    	""")
    	boolean existsByShopIdAndTableNumber(
    	    @Param("shopId") Long shopId,
    	    @Param("tableNumber") String tableNumber
    	);
}
