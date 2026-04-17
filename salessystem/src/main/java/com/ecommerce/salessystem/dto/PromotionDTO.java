package com.ecommerce.salessystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PromotionDTO {

    private String productId;
    private String description;
    private double discount;
    private List<String> targetUserIds;
}