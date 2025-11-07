package com.codenbugs.tickes.snacksale.infrastructure.inputadapters.event;

import com.codenbugs.tickes.snacksale.application.inputports.UpdatingStateSnackSaleInputPort;
import com.codenbugs.tickes.snacksale.application.usecases.updatestate.UpdateStateDto;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.infraestructure.inputadapters.event.RevSnackSaleEventListener;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class RevSnackSaleEventListenerTest {
    private UpdatingStateSnackSaleInputPort updatePort;
    private RevSnackSaleEventListener listener;

    @BeforeEach
    void setUp() {
        updatePort = mock(UpdatingStateSnackSaleInputPort.class);
        listener = new RevSnackSaleEventListener(updatePort);
    }

    @Test
    void shouldProcessValidPayload() {
        // Arrange
        UUID snackSaleId = UUID.randomUUID();
        Map<String, Object> payload = new HashMap<>();
        payload.put("snackSaleId", snackSaleId.toString());
        payload.put("state", "PAID");

        // Act
        listener.handleSnackSalePaymentEvent(payload);

        // Assert
        ArgumentCaptor<UpdateStateDto> captor = ArgumentCaptor.forClass(UpdateStateDto.class);
        verify(updatePort, times(1)).updateState(captor.capture());

        UpdateStateDto capturedDto = captor.getValue();
        assertThat(capturedDto.getId()).isEqualTo(snackSaleId);
        assertThat(capturedDto.getStatus()).isEqualTo(SnackSaleStatus.PAID);
    }

    @Test
    void shouldHandleInvalidStateGracefully() {
        // Arrange
        UUID snackSaleId = UUID.randomUUID();
        Map<String, Object> payload = new HashMap<>();
        payload.put("snackSaleId", snackSaleId.toString());
        payload.put("state", "INVALID_STATE");

        // Act
        listener.handleSnackSalePaymentEvent(payload);

        // Assert
        verify(updatePort, never()).updateState(any());
    }

    @Test
    void shouldHandleExceptionFromInputPort() {
        // Arrange
        UUID snackSaleId = UUID.randomUUID();
        Map<String, Object> payload = new HashMap<>();
        payload.put("snackSaleId", snackSaleId.toString());
        payload.put("state", "PAID");

        doThrow(new RuntimeException("Unexpected error")).when(updatePort).updateState(any());

        // Act
        listener.handleSnackSalePaymentEvent(payload);

        // Assert
        verify(updatePort, times(1)).updateState(any());
    }
}
