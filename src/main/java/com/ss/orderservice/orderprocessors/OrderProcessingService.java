package com.ss.orderservice.orderprocessors;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class OrderProcessingService {
    private final OrderQueue orderQueue;
    private final OrderConsumer orderConsumer;

    public OrderProcessingService(OrderQueue orderQueue, OrderConsumer orderConsumer) {
        this.orderQueue = orderQueue;
        this.orderConsumer = orderConsumer;
        this.startOrderProcessing();
    }

    public void startOrderProcessing() {
        if (orderConsumer.getConsumerActive() == null || !orderConsumer.getConsumerActive()) {
            orderConsumer.setConsumerActive(true);

            Thread consumerThread = new Thread(orderConsumer::consumerOrder);
            consumerThread.start();
        }
    }

    private boolean isProcessingActive() {
        return true == orderConsumer.getConsumerActive();
    }

    public void processOrder(String orderId) {
        if(!isProcessingActive()) {
            startOrderProcessing();
        }
        orderQueue.addOrder(orderId);
    }
}
