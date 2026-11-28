package com.Self.StartUp.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.MenuCategory;

@Repository
public interface MenuCategoryRepository
        extends JpaRepository<MenuCategory, Long> {

    List<MenuCategory> findAllByShop_ShopId(Long shopId);

    List<MenuCategory> findAllByShop_ShopIdAndIsActiveTrue(Long shopId);

    boolean existsByShop_ShopIdAndCategoryName(
            Long shopId, String categoryName);

    Optional<MenuCategory> findByCategoryIdAndShop_ShopId(
            Long categoryId, Long shopId);
}