package com.codenbugs.tickes.snacks.application.usecase.get;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacks.application.ports.output.FindSnackByIdOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class GetsnackByIdUseCaseTest {
    private FindSnackByIdOutputPort findSnackByIdOutputPort;
    private GetsnackByIdUseCase getSnackByIdUseCase;

    @BeforeEach
    void setUp() {
        findSnackByIdOutputPort = mock(FindSnackByIdOutputPort.class);
        getSnackByIdUseCase = new GetsnackByIdUseCase(findSnackByIdOutputPort);
    }

    @Test
    void shouldReturnSnackWhenFound() {
        // Arrange
        UUID snackId = UUID.randomUUID();
        SnackDomainEntity expectedSnack = new SnackDomainEntity(
                UUID.randomUUID(),
                "https://example.com/image.png",
                "Popcorn",
                "Classic buttered popcorn",
                new BigDecimal("25.00"),
                new BigDecimal("10.00")
        );

        when(findSnackByIdOutputPort.findById(snackId)).thenReturn(Optional.of(expectedSnack));

        // Act
        SnackDomainEntity result = getSnackByIdUseCase.getById(snackId);

        // Assert
        assertNotNull(result);
        assertEquals(expectedSnack, result);
        verify(findSnackByIdOutputPort, times(1)).findById(snackId);
    }

    @Test
    void shouldThrowEntityNotFountWhenSnackDoesNotExist() {
        // Arrange
        UUID snackId = UUID.randomUUID();
        when(findSnackByIdOutputPort.findById(snackId)).thenReturn(Optional.empty());

        // Act + Assert
        EntityNotFount ex = assertThrows(EntityNotFount.class, () -> getSnackByIdUseCase.getById(snackId));
        assertTrue(ex.getMessage().contains("Snack no encontrado con id"));
        verify(findSnackByIdOutputPort, times(1)).findById(snackId);
    }
}
