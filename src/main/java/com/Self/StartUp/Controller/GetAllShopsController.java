package com.Self.StartUp.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.Self.StartUp.Entity.MenuCategory;
import com.Self.StartUp.Service.GetAllShopsService;

@RestController
@RequestMapping("/api/admin")
public class GetAllShopsController {

    @Autowired
    private GetAllShopsService getAllShopsService;

    @GetMapping("/MyShops")
    public ResponseEntity<?> getMyShops(Authentication authentication) {

        String mobile = authentication.getName();

        return ResponseEntity.ok(getAllShopsService.getMyShops(mobile));
    }
}