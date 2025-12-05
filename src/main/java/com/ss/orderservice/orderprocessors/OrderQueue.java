package com.ss.orderservice.orderprocessors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@Component
public class OrderQueue {
    private static final Logger log = LoggerFactory.getLogger(OrderQueue.class);
    BlockingQueue<String> queue = new LinkedBlockingQueue<>();

    public void addOrder(String orderId) {
        try {
            queue.put(orderId);
        } catch (InterruptedException e) {
            log.error("Failed to add order ID: {} to the queue", orderId, e);
            throw new RuntimeException(e);
        }
    }

    public String getOrder() {
        try {
            return queue.take();
        } catch (InterruptedException e) {
            log.error("Failed to retrieve order from the queue", e);
            throw new RuntimeException(e);
        }
    }
}
