package com.codenbugs.tickes.snacks.infrastructure.outputadapter.event;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.core.env.Environment;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class SnackEventPublisherTest {
    private AmqpTemplate amqpTemplate;
    private Environment environment;
    private SnackEventPublisher snackEventPublisher;

    @BeforeEach
    void setUp() {
        amqpTemplate = mock(AmqpTemplate.class);
        environment = mock(Environment.class);

        when(environment.getProperty("rabbitmq.exchange", "snack.exchange"))
                .thenReturn("snack.exchange");
        when(environment.getProperty("rabbitmq.routing.created", "snack.created"))
                .thenReturn("snack.created");

        snackEventPublisher = new SnackEventPublisher(amqpTemplate, environment);
    }

    @Test
    void shouldPublishSnackCreatedEventWithCorrectPayload() {
        // Arrange
        UUID id = UUID.randomUUID();
        UUID cinemaId = UUID.randomUUID();

        SnackDomainEntity snack = mock(SnackDomainEntity.class);
        when(snack.getId()).thenReturn(id);
        when(snack.getCinemaId()).thenReturn(cinemaId);
        when(snack.getName()).thenReturn("Popcorn");
        when(snack.getPrice()).thenReturn(BigDecimal.valueOf(25.00));

        ArgumentCaptor<Map<String, Object>> payloadCaptor = ArgumentCaptor.forClass(Map.class);

        // Act
        snackEventPublisher.publishSnackCreatedEvent(snack);

        // Assert
        verify(amqpTemplate, times(1))
                .convertAndSend(eq("snack.exchange"), eq("snack.created"), payloadCaptor.capture());

        Map<String, Object> payload = payloadCaptor.getValue();

        assertThat(payload).containsEntry("id", id);
        assertThat(payload).containsEntry("cinemaId", cinemaId);
        assertThat(payload).containsEntry("name", "Popcorn");
        assertThat(payload).containsEntry("price", BigDecimal.valueOf(25.00));
    }
}
