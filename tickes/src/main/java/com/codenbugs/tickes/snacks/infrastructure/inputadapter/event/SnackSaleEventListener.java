package com.codenbugs.tickes.snacks.infrastructure.inputadapter.event;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class SnackSaleEventListener {

    @RabbitListener(queues = "snack.sale.queue")
    public void handleSaleEvent(Map<String, Object> payload) {
        System.out.println("Received sale event: " + payload);
    }

    @RabbitListener(queues = "snack.created.queue")
    public void handleSnackCreatedEvent(Map<String, Object> payload) {
        System.out.println(" Received creation event: " + payload);
    }
}
