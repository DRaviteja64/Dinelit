package com.Self.StartUp.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.Self.StartUp.Entity.MenuCategory;
import com.Self.StartUp.Service.UserGetCategoryService;

@RestController
@RequestMapping("/api/customer")
@CrossOrigin
public class UserGetCategoryController {

    @Autowired
    private UserGetCategoryService userGetCategoryService;

    @GetMapping("/qr/{qrToken}/categories")
    public ResponseEntity<List<MenuCategory>> getCategories(
            @PathVariable String qrToken) {

        List<MenuCategory> categories =
                userGetCategoryService.getCategories(qrToken);

        return ResponseEntity.ok(categories);
    }
}