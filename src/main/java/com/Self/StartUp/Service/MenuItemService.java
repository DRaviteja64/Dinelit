package com.Self.StartUp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Self.StartUp.Entity.MenuCategory;
import com.Self.StartUp.Entity.MenuItem;
import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Entity.Shops;

import com.Self.StartUp.Repository.MenuCategoryRepository;
import com.Self.StartUp.Repository.MenuItemRepository;
import com.Self.StartUp.Repository.ShopOwnerRepository;
import com.Self.StartUp.Repository.ShopsRepository;

import com.Self.StartUp.Request.CreateMenuItemRequest;

@Service
public class MenuItemService {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private MenuCategoryRepository menuCategoryRepository;

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    @Autowired
    private ShopsRepository shopsRepository;
    
    @Transactional(readOnly = true)
    public List<MenuItem> getAvailableMenuItems(String qrToken, Long categoryId) {
        if (qrToken == null || categoryId == null) {
            throw new IllegalArgumentException("Shop ID and Category ID must not be null");
        }
        return menuItemRepository.findAvailableMenuItems(qrToken, categoryId);
    }


    // Add Menu Item
    @Transactional
    public MenuItem addMenuItem(Long shopId, String mobile,
            CreateMenuItemRequest request) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Owner not found"));

        Shops shop = shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Shop not found or access denied"));

        MenuCategory category = menuCategoryRepository
                .findByCategoryIdAndShop_ShopId(request.getCategoryId(), shopId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found in this shop"));

        if (request.getItemName() == null || request.getItemName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Item name is required");
        }

        if (request.getPrice() == null || request.getPrice().signum() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Valid price is required");
        }

        MenuItem item = new MenuItem();

        item.setShop(shop);
        item.setCategory(category);
        item.setItemName(request.getItemName());
        item.setDescription(request.getDescription());
        item.setPrice(request.getPrice());
        item.setImageUrl(request.getImageUrl());
        item.setAvailable(true);

        return menuItemRepository.save(item);
    }


    // Get All Menu Items
    public List<MenuItem> getMenuItems(Long shopId, String mobile) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Owner not found"));

        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Shop not found or access denied"));

        return menuItemRepository.findAllByShop_ShopId(shopId);
    }


    // Update Menu Item
    @Transactional
    public MenuItem updateMenuItem(Long shopId, Long itemId, String mobile,
            CreateMenuItemRequest request) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Owner not found"));

        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Shop not found or access denied"));

        MenuItem item = menuItemRepository
                .findByItemIdAndShop_ShopId(itemId, shopId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Menu item not found"));

        MenuCategory category = menuCategoryRepository
                .findByCategoryIdAndShop_ShopId(request.getCategoryId(), shopId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Category not found in this shop"));

        if (request.getItemName() == null || request.getItemName().isBlank()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Item name is required");
        }

        if (request.getPrice() == null || request.getPrice().signum() < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Valid price is required");
        }

        item.setCategory(category);
        item.setItemName(request.getItemName());
        item.setDescription(request.getDescription());
        item.setPrice(request.getPrice());
        item.setImageUrl(request.getImageUrl());

        return menuItemRepository.save(item);
    }


    // Change Item Availability
    @Transactional
    public MenuItem changeAvailability(Long shopId, Long itemId,
            String mobile, boolean available) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Owner not found"));

        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Shop not found or access denied"));

        MenuItem item = menuItemRepository
                .findByItemIdAndShop_ShopId(itemId, shopId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Menu item not found"));

        item.setAvailable(available);

        return menuItemRepository.save(item);
    }
}