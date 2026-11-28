package com.Self.StartUp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Self.StartUp.Entity.ShopOwner;
import com.Self.StartUp.Service.ShopOwnerService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ShopOwnerController {

    @Autowired
    private ShopOwnerService shopOwnerService;

    @PostMapping("/RegistershopOwners")
    public ResponseEntity<ShopOwner> createShopOwner(@Valid @RequestBody ShopOwner shopOwner) {
        shopOwner.setRole("ADMIN");
        ShopOwner savedOwner = shopOwnerService.SaveShopOwner(shopOwner);
        return new ResponseEntity<>(savedOwner, HttpStatus.CREATED);
    }
}
