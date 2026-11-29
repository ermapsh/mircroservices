package com.ermapsh.ecommerce.orderService.dto;

import lombok.Data;

@Data
public class OrderRequestItemDto {
    Long id;
    Long productId;
    Integer quantity;
}
