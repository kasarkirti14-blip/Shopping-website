package com.telusko.Springecom1.model.dto;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(String orderId, String customerName, String email, String status, LocalDate orderDate,
                            List<OrderItemResponse> item) {
}
