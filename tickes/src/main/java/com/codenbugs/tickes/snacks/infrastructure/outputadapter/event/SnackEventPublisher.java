package com.codenbugs.tickes.snacks.infrastructure.outputadapter.event;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;

@Component
public class SnackEventPublisher {

    private final AmqpTemplate amqpTemplate;
    private final String exchange;
    private final String routingKeyCreated;

    public SnackEventPublisher(AmqpTemplate amqpTemplate, org.springframework.core.env.Environment env) {
        this.amqpTemplate = amqpTemplate;
        this.exchange = env.getProperty("rabbitmq.exchange", "snack.exchange");
        this.routingKeyCreated = env.getProperty("rabbitmq.routing.created", "snack.created");
    }

    public void publishSnackCreatedEvent(SnackDomainEntity snack) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("id", snack.getId());
        payload.put("cinemaId", snack.getCinemaId());
        payload.put("name", snack.getName());
        payload.put("price", snack.getPrice());
        amqpTemplate.convertAndSend(exchange, routingKeyCreated, payload);
    }
}
