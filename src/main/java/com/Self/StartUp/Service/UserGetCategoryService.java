package com.Self.StartUp.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.Self.StartUp.Entity.MenuCategory;
import com.Self.StartUp.Entity.QrCode;

import com.Self.StartUp.Repository.QrCodeRepository;
import com.Self.StartUp.Repository.MenuCategoryRepository;

@Service
public class UserGetCategoryService {

    @Autowired
    private QrCodeRepository qrCodeRepository;

    @Autowired
    private MenuCategoryRepository menuCategoryRepository;

    @Transactional(readOnly = true)
    public List<MenuCategory> getCategories(String qrToken) {

        // Find active QR code
        QrCode qrCode = qrCodeRepository
                .findByQrTokenAndIsActiveTrue(qrToken)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Invalid or inactive QR code"));

        // Get shop ID from QR code
        Long shopId = qrCode.getShop().getShopId();

        // Get active categories belonging to that shop
        return menuCategoryRepository
                .findAllByShop_ShopIdAndIsActiveTrue(shopId);
    }
}