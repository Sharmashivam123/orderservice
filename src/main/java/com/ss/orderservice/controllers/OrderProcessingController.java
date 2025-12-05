package com.ss.orderservice.controllers;

import com.ss.orderservice.exceptions.OrderProcessingException;
import com.ss.orderservice.orderprocessors.OrderProcessingService;
import com.ss.orderservice.orderprocessors.OrderQueue;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/process")
@Slf4j
@AllArgsConstructor
public class OrderProcessingController {

    private final OrderProcessingService orderProcessingService;

    @PostMapping("/{orderId}")
    public void processOrder(@PathVariable String orderId) throws OrderProcessingException {
        log.info("Processing order with ID: {}", orderId);
        if (Integer.parseInt(orderId) <= 0) {
            log.error("Invalid order ID: {}", orderId);
            throw new OrderProcessingException("Order ID must be positive.");
        }
        orderProcessingService.processOrder(orderId);
        log.info("Order with ID: {} processed successfully.", orderId);
    }
}
