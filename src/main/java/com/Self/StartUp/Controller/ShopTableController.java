package com.Self.StartUp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Self.StartUp.Entity.ShopTable;
import com.Self.StartUp.Response.ShopTableQrResponse;
import com.Self.StartUp.Service.ShopTableService;

@RestController
@RequestMapping("/api/admin")
@PreAuthorize("hasRole('ADMIN')") // Secures all endpoints in this controller
public class ShopTableController {

    @Autowired
    private ShopTableService shopTableService;

    @PostMapping("/ShopTableAdd")
    public ResponseEntity<ShopTableQrResponse> addShop(
            @RequestBody ShopTable shop) {

        ShopTableQrResponse response =
                shopTableService.addShopTable(shop);

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/ShopTableUpdate/{id}")
    public ResponseEntity<?> updateShopTable(@PathVariable Long id, @RequestBody ShopTable shopTable) {
        try {
            ShopTable savedTable = shopTableService.updateShopTable(id, shopTable);
            if (savedTable == null) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.ok(savedTable);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body(e.getMessage());
        }
    }
    
    @GetMapping("/api/public/ShopTableList/{id}")
    public ResponseEntity<List<ShopTable>> getAllTablesByShop(@PathVariable Long id) {
        List<ShopTable> tables = shopTableService.listShopTable(id);
        return ResponseEntity.ok(tables);
    }
}
