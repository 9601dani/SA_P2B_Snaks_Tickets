package com.codenbugs.tickes.snacks.infrastructure.inputadapter.event;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

public class SnackSaleEventListenerTest {
    private SnackSaleEventListener listener;

    @BeforeEach
    void setUp() {
        listener = new SnackSaleEventListener();
    }

    @Test
    void shouldHandleSaleEventWithoutExceptions() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "snackId", "1234",
                "quantity", 2,
                "total", 15.50
        );

        // Act & Assert
        assertDoesNotThrow(() -> listener.handleSaleEvent(payload));
    }

    @Test
    void shouldHandleSnackCreatedEventWithoutExceptions() {
        // Arrange
        Map<String, Object> payload = Map.of(
                "snackId", "5678",
                "name", "Nachos",
                "price", 20.0
        );

        // Act & Assert
        assertDoesNotThrow(() -> listener.handleSnackCreatedEvent(payload));
    }
}
