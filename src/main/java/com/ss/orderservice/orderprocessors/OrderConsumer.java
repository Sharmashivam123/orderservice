package com.ss.orderservice.orderprocessors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderConsumer {
    private final OrderQueue orderQueue;
    private Boolean consumerActive;

    public OrderConsumer(OrderQueue orderQueue) {
        this.orderQueue = orderQueue;
    }

    public void setConsumerActive(Boolean consumerActive) {
        this.consumerActive = consumerActive;
    }

    public Boolean getConsumerActive() {
        return consumerActive;
    }

    public void consumerOrder() {
        while(consumerActive) {
            String orderId = orderQueue.getOrder();
            log.info("Consumed order with ID: {}", orderId);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
