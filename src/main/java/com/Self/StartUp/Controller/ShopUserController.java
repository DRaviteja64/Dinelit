package com.Self.StartUp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Self.StartUp.Request.CreateShopManagerRequest;
import com.Self.StartUp.Service.ShopManagerService;

@RestController
@RequestMapping("/api/admin/shops/{shopId}/users")
public class ShopUserController {

    @Autowired
    private ShopManagerService shopManagerService;

    // Owner adds a manager to a particular shop
    @PostMapping("AddShopManager")
    public ResponseEntity<?> addShopUser(
            @PathVariable Long shopId,
            @RequestBody CreateShopManagerRequest request,
            Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(shopManagerService.addShopUser(shopId, mobile, request));
    }

    // Owner views managers of a particular shop
    @GetMapping
    public ResponseEntity<?> getShopUsers(
            @PathVariable Long shopId,
            Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.ok(
                shopManagerService.getShopUsers(shopId, mobile));
    }
}