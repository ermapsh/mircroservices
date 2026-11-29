package com.ermapsh.ecommerce.inventoryService.dto;

import lombok.*;

import java.util.UUID;

@Data
public class ProductDto {
    private Long id;
    private String title;
    private Double price;
    private Integer stock;
}