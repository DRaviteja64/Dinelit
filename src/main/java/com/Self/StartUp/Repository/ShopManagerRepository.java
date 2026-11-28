package com.Self.StartUp.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.ShopManager;

@Repository
public interface ShopManagerRepository extends JpaRepository<ShopManager, Long> {

    boolean existsByUsername(String username);

    List<ShopManager> findAllByShop_ShopId(Long shopId);
}