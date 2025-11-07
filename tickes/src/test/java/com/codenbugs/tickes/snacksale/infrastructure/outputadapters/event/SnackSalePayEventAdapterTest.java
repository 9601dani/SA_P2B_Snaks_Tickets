package com.codenbugs.tickes.snacksale.infrastructure.outputadapters.event;

import com.codenbugs.tickes.common.infrastructure.exception.NotificationSendException;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import com.codenbugs.tickes.snacksale.infraestructure.outputadapters.event.SnackSalePayEventAdapter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;

import java.math.BigDecimal;
import java.util.UUID;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class SnackSalePayEventAdapterTest {
    private AmqpTemplate amqpTemplateMock;
    private Environment envMock;
    private SnackSalePayEventAdapter adapter;

    @BeforeEach
    void setUp() {
        amqpTemplateMock = mock(AmqpTemplate.class);
        envMock = mock(Environment.class);

        when(envMock.getProperty("rabbitmq.exchange.snackSale", "snackSale.exchange"))
                .thenReturn("test.exchange");
        when(envMock.getProperty("rabbitmq.routing.snackSale_created", "snackSale.created"))
                .thenReturn("test.routingKey");

        adapter = new SnackSalePayEventAdapter(amqpTemplateMock, envMock);
        adapter.init();
    }

    private SnacksSaleDomainEntity mockEntity() {
        return new SnacksSaleDomainEntity(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                null,
                BigDecimal.valueOf(50),
                null,
                null,
                UUID.randomUUID()
        );
    }

    @Test
    void paySnackSaleEvent_ShouldSendMessage() {
        SnacksSaleDomainEntity entity = mockEntity();
        UUID snackSaleId = UUID.randomUUID();

        adapter.paySnackSaleEvent(entity, snackSaleId);

        ArgumentCaptor<String> exchangeCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<String> routingKeyCaptor = ArgumentCaptor.forClass(String.class);
        ArgumentCaptor<Map> payloadCaptor = ArgumentCaptor.forClass(Map.class);

        verify(amqpTemplateMock, times(1)).convertAndSend(
                exchangeCaptor.capture(),
                routingKeyCaptor.capture(),
                payloadCaptor.capture()
        );

        assertEquals("test.exchange", exchangeCaptor.getValue());
        assertEquals("test.routingKey", routingKeyCaptor.getValue());
        assertEquals(entity.getWalletId(), payloadCaptor.getValue().get("walletId"));
        assertEquals(entity.getTotalPrice(), payloadCaptor.getValue().get("amount"));
        assertEquals("debit_snack", payloadCaptor.getValue().get("typeTransaction"));
        assertEquals(snackSaleId, payloadCaptor.getValue().get("snackSaleId"));
        assertEquals(true, payloadCaptor.getValue().get("createEventPayment"));
    }

    @Test
    void paySnackSaleEvent_WhenAmqpFails_ShouldThrowNotificationSendException() {
        SnacksSaleDomainEntity entity = mockEntity();
        UUID snackSaleId = UUID.randomUUID();

        doThrow(new RuntimeException("AMQP down")).when(amqpTemplateMock)
                .convertAndSend(anyString(), anyString(), any(Map.class));

        NotificationSendException exception = assertThrows(
                NotificationSendException.class,
                () -> adapter.paySnackSaleEvent(entity, snackSaleId)
        );

        assertTrue(exception.getMessage().contains("Error al enviar evento de pago del Snack Sale"));
    }

}
