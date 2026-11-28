package com.Self.StartUp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Self.StartUp.Entity.MenuCategory;
import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Entity.Shops;
import com.Self.StartUp.Repository.MenuCategoryRepository;
import com.Self.StartUp.Repository.ShopOwnerRepository;
import com.Self.StartUp.Repository.ShopsRepository;
import com.Self.StartUp.Request.CreateMenuCategoryRequest;

@Service
public class MenuCategoryService {

    @Autowired
    private MenuCategoryRepository menuCategoryRepository;

    @Autowired
    private ShopOwnerRepository shopOwnerRepository;

    @Autowired
    private ShopsRepository shopsRepository;


    // Add Category
    @Transactional
    public MenuCategory addCategory(
            Long shopId,
            String mobile,
            CreateMenuCategoryRequest request) {

        // 1. Find logged-in owner
        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Owner not found"));

        // 2. Verify shop ownership
        Shops shop = shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Shop not found or access denied"));

        // 3. Check duplicate category
        if (menuCategoryRepository.existsByShop_ShopIdAndCategoryName(
                shopId, request.getCategoryName())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category already exists");
        }

        // 4. Create category
        MenuCategory category = new MenuCategory();

        category.setShop(shop);
        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());
        category.setActive(true);

        // 5. Save category
        return menuCategoryRepository.save(category);
    }


    // Get all active categories
    public List<MenuCategory> getCategories(
            Long shopId, String mobile) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Owner not found"));

        // Verify ownership
        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Shop not found or access denied"));

        return menuCategoryRepository
                .findAllByShop_ShopIdAndIsActiveTrue(shopId);
    }


    // Update Category
    @Transactional
    public MenuCategory updateCategory(
            Long shopId,
            Long categoryId,
            String mobile,
            CreateMenuCategoryRequest request) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Owner not found"));

        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Shop not found or access denied"));

        MenuCategory category = menuCategoryRepository
                .findByCategoryIdAndShop_ShopId(categoryId, shopId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category not found"));

        if (!category.getCategoryName().equals(request.getCategoryName())
                && menuCategoryRepository.existsByShop_ShopIdAndCategoryName(
                        shopId, request.getCategoryName())) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Category name already exists");
        }

        category.setCategoryName(request.getCategoryName());
        category.setDescription(request.getDescription());

        return menuCategoryRepository.save(category);
    }


    // Deactivate Category
    @Transactional
    public String deactivateCategory(
            Long shopId,
            Long categoryId,
            String mobile) {

        ShopOwner owner = shopOwnerRepository.findByMobile(mobile)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND, "Owner not found"));

        shopsRepository.findByShopIdAndOwner(shopId, owner)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Shop not found or access denied"));

        MenuCategory category = menuCategoryRepository
                .findByCategoryIdAndShop_ShopId(categoryId, shopId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category not found"));

        category.setActive(false);

        menuCategoryRepository.save(category);

        return "Category deactivated successfully";
    }
}