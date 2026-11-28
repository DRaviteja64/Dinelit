package com.Self.StartUp.Service;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Self.StartUp.Entity.QrCode;
import com.Self.StartUp.Entity.ShopTable;
import com.Self.StartUp.Exception.ShopTableException;
import com.Self.StartUp.Repository.QrCodeRepository;
import com.Self.StartUp.Repository.ShopTableRepository;
import com.Self.StartUp.Response.ShopTableQrResponse;

@Service
public class ShopTableService {

    @Value("${app.frontend-base-url}")
    private String frontendBaseUrl;

    @Value("${app.backend-base-url}")
    private String backendBaseUrl;

    @Autowired
    private QrCodeRepository qrCodeRepository;

    @Autowired
    private QrGeneratorService qrGeneratorService;

    @Autowired
    private QrImageStorageService qrImageStorageService;

    @Autowired
    private ShopTableRepository shopTableRepository;


    // =========================================
    // ADD TABLE + GENERATE QR CODE
    // =========================================

    public ShopTableQrResponse addShopTable(ShopTable s) {

        if (s.getShop() == null || s.getShop().getShopId() == null) {
            throw new RuntimeException("Shop ID is required");
        }

        Long shopId = s.getShop().getShopId();

        if (s.getTableNumber() == null || s.getTableNumber().isBlank()) {
            throw new RuntimeException("Table number is required");
        }

        if (shopTableRepository.existsByShopIdAndTableNumber(
                shopId, s.getTableNumber())) {
            throw new RuntimeException("Table number already exists");
        }

        s.setTableStatus("INACTIVE");

        // Save table
        ShopTable savedTable = shopTableRepository.save(s);

        // Generate unique QR token
        String token = UUID.randomUUID().toString();

        // QR directly contains customer menu API URL
        String menuUrl = backendBaseUrl
                + "/api/customer/menu/" + token+"/categories";

        // Generate QR image
        byte[] qrImage = qrGeneratorService.generateQr(menuUrl);

        // Save QR image
        String imagePath = qrImageStorageService.saveQrImage(
                savedTable.getTableId(), qrImage);

        // Save QR details
        QrCode qrCode = new QrCode();
        qrCode.setShop(savedTable.getShop());
        qrCode.setTable(savedTable);
        qrCode.setQrToken(token);
        qrCode.setQrImageUrl(imagePath);
        qrCode.setActive(true);

        qrCodeRepository.save(qrCode);

        // Prepare response
        ShopTableQrResponse response = new ShopTableQrResponse();

        response.setTableId(savedTable.getTableId());
        response.setTableNumber(savedTable.getTableNumber());
        response.setTableCapacity(savedTable.getTableCapacity());
        response.setTableStatus(savedTable.getTableStatus());
        response.setQrToken(token);
        response.setQrImageUrl(backendBaseUrl + imagePath);

        return response;
    }


    // =========================================
    // UPDATE TABLE
    // =========================================

    @Transactional
    public ShopTable updateShopTable(Long id, ShopTable s) {

        // 1. Find existing table
        ShopTable existing = shopTableRepository.findById(id)
                .orElseThrow(() -> new ShopTableException(
                        "Table not found with id: " + id,
                        HttpStatus.NOT_FOUND
                ));

        // 2. Validate table number if supplied
        String finalTableNumber = existing.getTableNumber();

        if (s.getTableNumber() != null) {

            if (s.getTableNumber().trim().isEmpty()) {
                throw new ShopTableException(
                        "Table number cannot be empty",
                        HttpStatus.BAD_REQUEST
                );
            }

            finalTableNumber = s.getTableNumber().trim();
        }

        Long shopId = existing.getShop().getShopId();

        // 3. Check duplicate table number
        boolean duplicateExists = shopTableRepository.isTableNameTaken(
                shopId,
                finalTableNumber,
                id
        );

        if (duplicateExists) {
            throw new ShopTableException(
                    "Table number '" + finalTableNumber
                            + "' already exists in this shop.",
                    HttpStatus.CONFLICT
            );
        }

        // 4. Update table number
        existing.setTableNumber(finalTableNumber);

        // 5. Update capacity
        if (s.getTableCapacity() != null) {

            if (s.getTableCapacity() <= 0) {
                throw new ShopTableException(
                        "Table capacity must be greater than zero",
                        HttpStatus.BAD_REQUEST
                );
            }

            existing.setTableCapacity(s.getTableCapacity());
        }

        // 6. Update status
        if (s.getTableStatus() != null) {

            String status = s.getTableStatus().trim().toUpperCase();

            if (!status.equals("ACTIVE") && !status.equals("INACTIVE")) {
                throw new ShopTableException(
                        "Invalid table status. Use ACTIVE or INACTIVE",
                        HttpStatus.BAD_REQUEST
                );
            }

            existing.setTableStatus(status);
        }

        // IMPORTANT:
        // Do not change the shop association.
        // Do not generate a new QR token.
        // Do not generate a new QR image.

        return shopTableRepository.save(existing);
    }


    // =========================================
    // GET ALL TABLES OF A SHOP
    // =========================================

    @Transactional(readOnly = true)
    public List<ShopTable> listShopTable(Long shopId) {

        return shopTableRepository.findAllByShop_ShopId(shopId);
    }

}