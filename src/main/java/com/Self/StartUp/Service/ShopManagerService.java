package com.Self.StartUp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Self.StartUp.Entity.ShopManager;
import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Entity.Shops;
import com.Self.StartUp.Repository.ShopManagerRepository;
import com.Self.StartUp.Repository.ShopOwnerRepository;
import com.Self.StartUp.Repository.ShopsRepository;
import com.Self.StartUp.Request.CreateShopManagerRequest;

@Service
public class ShopManagerService {

    @Autowired
    private ShopManagerRepository shopManagerRepository;

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    @Autowired
    private ShopsRepository shopsRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // Add Manager
    @Transactional
    public ShopManager addShopUser(
            Long shopId,
            String mobile,
            CreateShopManagerRequest request) {

        // 1. Find logged-in owner
        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Owner not found"));

        // 2. Check whether shop belongs to owner
        Shops shop = shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Shop not found or access denied"));

        // 3. Check username
        if (shopManagerRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Username already exists");
        }

        // 4. Create ShopManager object
        ShopManager manager = new ShopManager();

        manager.setShop(shop);
        manager.setUsername(request.getUsername());

        // 5. Encode password
        manager.setPassword(
                passwordEncoder.encode(request.getPassword()));

        manager.setFullName(request.getFullName());
        manager.setMobile(request.getMobile());

        // 6. Set default role and status
        manager.setRole("SHOP_MANAGER");
        manager.setActive(true);

        // 7. Save manager
        return shopManagerRepository.save(manager);
    }


    // Get all managers of a particular shop
    public List<ShopManager> getShopUsers(Long shopId, String mobile) {

        // 1. Find owner
        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Owner not found"));

        // 2. Verify shop ownership
        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Shop not found or access denied"));

        // 3. Get managers
        return shopManagerRepository.findAllByShop_ShopId(shopId);
    }
}