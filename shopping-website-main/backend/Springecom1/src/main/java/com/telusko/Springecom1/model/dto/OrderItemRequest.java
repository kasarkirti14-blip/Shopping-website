package com.telusko.Springecom1.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}