package com.Self.StartUp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Self.StartUp.Entity.MenuItem;
import com.Self.StartUp.Service.MenuItemService;

@RestController
@RequestMapping("/api/customer")
//@CrossOrigin(origins = "*")
public class UserGetCategoryItemsController {

    @Autowired
    private MenuItemService menuItemService;

    @GetMapping("/menu/{qrToken}/categories/{categoryId}")
    public ResponseEntity<List<MenuItem>> items(
            @PathVariable String qrToken,
            @PathVariable Long categoryId) {

        List<MenuItem> items =
                menuItemService.getAvailableMenuItems(qrToken, categoryId);

        return ResponseEntity.ok(items);
    }
}