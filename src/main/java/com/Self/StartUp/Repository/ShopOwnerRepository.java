package com.Self.StartUp.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Self.StartUp.Entity.ShopOwner;

@Repository
public interface ShopOwnerRepository extends JpaRepository<ShopOwner, Long> {

    boolean existsByEmail(String email);

    boolean existsByMobile(String mobile);

    Optional<ShopOwner> findByMobile(String mobile);

}