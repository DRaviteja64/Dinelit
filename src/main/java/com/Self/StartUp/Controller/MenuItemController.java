package com.Self.StartUp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.Self.StartUp.Entity.MenuItem;
import com.Self.StartUp.Request.CreateMenuItemRequest;
import com.Self.StartUp.Service.MenuItemService;

@RestController
@RequestMapping("/api/admin/shops/{shopId}/menu-items")
public class MenuItemController {

    @Autowired
    private MenuItemService menuItemService;


    // Add Menu Item
    @PostMapping("AddItem")
    public ResponseEntity<?> addMenuItem(
            @PathVariable Long shopId,
            @RequestBody CreateMenuItemRequest request,
            Authentication authentication) {

        String mobile = authentication.getName();

        MenuItem item = menuItemService.addMenuItem(shopId, mobile, request);

        return ResponseEntity.status(HttpStatus.CREATED).body(item);
    }

    // Get All Menu Items
    @GetMapping("GetItems")
    public ResponseEntity<List<MenuItem>> getMenuItems(
            @PathVariable Long shopId,
            Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.ok(
                menuItemService.getMenuItems(shopId, mobile));
    }

    // Update Menu Item
    @PutMapping("Update/{itemId}")
    public ResponseEntity<?> updateMenuItem(
            @PathVariable Long shopId,
            @PathVariable Long itemId,
            @RequestBody CreateMenuItemRequest request,
            Authentication authentication) {

        String mobile = authentication.getName();

        MenuItem item = menuItemService.updateMenuItem(
                shopId, itemId, mobile, request);

        return ResponseEntity.ok(item);
    }

    // Change Availability
    @PutMapping("/{itemId}/availability")
    public ResponseEntity<?> changeAvailability(
            @PathVariable Long shopId,
            @PathVariable Long itemId,
            @RequestParam boolean available,
            Authentication authentication) {

        String mobile = authentication.getName();

        MenuItem item = menuItemService.changeAvailability(
                shopId, itemId, mobile, available);

        return ResponseEntity.ok(item);
    }
}