package com.viet.dream_shop.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartDto {
    private Long cartId;
    private Set<CartItemDto> items;
    private BigDecimal totalAmount;
}