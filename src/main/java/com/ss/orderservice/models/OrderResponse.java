package com.ss.orderservice.models;

public record OrderResponse(
    Long orderId,
    String productName,
    Integer quantity,
    Double price
) {
}
