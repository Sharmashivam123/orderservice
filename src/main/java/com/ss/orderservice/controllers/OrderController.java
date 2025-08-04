package com.ss.orderservice.controllers;

import com.ss.orderservice.models.OrderResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/orders")
@Slf4j
public class OrderController {

    @GetMapping("user/{userId}")
    public List<OrderResponse> getOrders(@PathVariable("userId") String userId) {
        log.info("Fetching orders");
        return List.of(
                new OrderResponse(1L, "Product A", 2, 29.99),
                new OrderResponse(2L, "Product B", 1, 49.99)
        );
    }
}
