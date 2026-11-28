package com.Self.StartUp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.Self.StartUp.Request.CreateShopRequest;
import com.Self.StartUp.Entity.Shops;
import com.Self.StartUp.Service.ShopsService;

@RestController
@RequestMapping("/api/admin")
public class ShopController {

    @Autowired
    private ShopsService shopsService;

    @PostMapping("/shopData")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Shops> shopsData(
            @RequestBody CreateShopRequest request,
            Authentication authentication) {

        String mobile = authentication.getName();

        Shops savedShop = shopsService.SaveShopsData(request, mobile);

        return ResponseEntity.ok(savedShop);
    }
}