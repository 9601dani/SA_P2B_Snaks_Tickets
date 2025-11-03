package com.codenbugs.tickes.snacksale.infraestructure.outputadapters.event;

import com.codenbugs.tickes.common.infrastructure.exception.NotificationSendException;
import com.codenbugs.tickes.snacksale.application.outputports.events.PaySnackTicketEventPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SnackSalePayEventAdapter implements PaySnackTicketEventPort {
    private final AmqpTemplate amqpTemplate;
    private final Environment env;

    private String exchange;
    private String routingKey;

    @PostConstruct
    public void init() {
        this.exchange = env.getProperty("rabbitmq.exchange.snackSale", "snackSale.exchange");
        this.routingKey = env.getProperty("rabbitmq.routing.snackSale_created", "snackSale.created");

        if (amqpTemplate instanceof org.springframework.amqp.rabbit.core.RabbitTemplate rabbitTemplate) {
            rabbitTemplate.setMessageConverter(new org.springframework.amqp.support.converter.Jackson2JsonMessageConverter());
        }
    }

    @Override
    public void paySnackSaleEvent(SnacksSaleDomainEntity entity, UUID idSnackSale) {
        Map<String, Object> payload = new HashMap<>();
        payload.put("walletId", entity.getWalletId());
        payload.put("amount", entity.getTotalPrice());
        payload.put("typeTransaction", "debit_snack");
        payload.put("snackSaleId", idSnackSale);
        payload.put("createEventPayment", true);

        try {
            amqpTemplate.convertAndSend(exchange, routingKey, payload);
        } catch (Exception e) {
            throw new NotificationSendException("Error al enviar evento de pago del Snack Sale: " + e.getMessage());
        }
    }
}
