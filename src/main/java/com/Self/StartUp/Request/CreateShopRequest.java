package com.Self.StartUp.Request;


import lombok.Data;

@Data
public class CreateShopRequest {

    private String shopName;

    private String description;

    private String address;

    private String mobile;

    private String logoUrl;

    private Long planId;
}
