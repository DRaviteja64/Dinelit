package com.Self.StartUp.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Entity.Shops;

@Repository
public interface ShopsRepository extends JpaRepository<Shops, Long> {

    @Modifying
    @Query("UPDATE Shops s SET s.isActive = false " +
           "WHERE s.validUntil <= :now AND s.isActive = true")
    int deactivateExpiredShops(@Param("now") LocalDateTime now);

    List<Shops> findAllByOwner(ShopOwner owner);

    Optional<Shops> findByShopIdAndOwner(Long shopId, ShopOwner owner);
}