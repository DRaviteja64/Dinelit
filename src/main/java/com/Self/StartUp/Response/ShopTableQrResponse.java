package com.Self.StartUp.Response;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ShopTableQrResponse {

    private Long tableId;
    private String tableNumber;
    private Integer tableCapacity;
    private String tableStatus;

    private String qrToken;
    private String qrImageUrl;
}