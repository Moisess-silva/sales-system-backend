package com.ecommerce.salessystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseDTO {

    private String productName;
    private double price;
    private LocalDate purchaseDate;
    private String customerId;
}