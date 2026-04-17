package com.ecommerce.salessystem.dto;

import lombok.Data;

import java.time.LocalDate;
@Data
public class ProductDTO {

    private String name;
    private double price;
    private double promotionalPrice;
    private String type;
    private String description;
    private LocalDate expirationDate;
}
