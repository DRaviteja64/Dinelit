package com.Self.StartUp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.Self.StartUp.Entity.MenuCategory;
import com.Self.StartUp.Request.CreateMenuCategoryRequest;
import com.Self.StartUp.Service.MenuCategoryService;

@RestController
@RequestMapping("/api/admin/shops/{shopId}/categories")
public class MenuCategoriesController {

    @Autowired
    private MenuCategoryService menuCategoryService;


    // Add Category
    @PostMapping("AddCategories")
    public ResponseEntity<?> addCategory(
            @PathVariable Long shopId,
            @RequestBody CreateMenuCategoryRequest request,
            Authentication authentication) {

        String mobile = authentication.getName();

        MenuCategory category = menuCategoryService.addCategory(
                shopId, mobile, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(category);
    }


    // Get Categories
    @GetMapping("/ListCategories")
    public ResponseEntity<List<MenuCategory>> getCategories(
            @PathVariable Long shopId,
            Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.ok(
                menuCategoryService.getCategories(shopId, mobile));
    }


    // Update Category
    @PutMapping("/{categoryId}")
    public ResponseEntity<?> updateCategory(
            @PathVariable Long shopId,
            @PathVariable Long categoryId,
            @RequestBody CreateMenuCategoryRequest request,
            Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.ok(
                menuCategoryService.updateCategory(
                        shopId, categoryId, mobile, request));
    }


    // Deactivate Category
    @PutMapping("/{categoryId}/deactivate")
    public ResponseEntity<?> deactivateCategory(
            @PathVariable Long shopId,
            @PathVariable Long categoryId,
            Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.ok(
                menuCategoryService.deactivateCategory(
                        shopId, categoryId, mobile));
    }
}