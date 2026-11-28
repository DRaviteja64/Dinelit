package com.Self.StartUp.Request;

import java.math.BigDecimal;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class CreateMenuItemRequest {

    private Long categoryId;

    private String itemName;

    private String description;

    private BigDecimal price;

    private String imageUrl;
}