package com.codenbugs.tickes.snacks.application.usecase.update;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacks.application.ports.output.FindSnackByIdOutputPort;
import com.codenbugs.tickes.snacks.application.ports.output.UpdateSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class UpdateSnackUseCaseTest {
    private UpdateSnackOutputPort updateSnackOutput;
    private FindSnackByIdOutputPort findSnackByIdOutputPort;
    private UpdateSnackUseCase useCase;

    @BeforeEach
    void setUp() {
        updateSnackOutput = mock(UpdateSnackOutputPort.class);
        findSnackByIdOutputPort = mock(FindSnackByIdOutputPort.class);
        useCase = new UpdateSnackUseCase(updateSnackOutput, findSnackByIdOutputPort);
    }

    @Test
    void shouldUpdateSnackSuccessfully() {
        // Arrange
        UUID snackId = UUID.randomUUID();
        UpdateSnackCase updateCase = new UpdateSnackCase(
                UUID.randomUUID(),
                "image.png",
                "Nachos",
                "Delicious cheesy nachos", // >10 chars
                new BigDecimal("25.00"),
                new BigDecimal("10.00"),
                true
        );

        SnackDomainEntity existingSnack = new SnackDomainEntity(
                UUID.randomUUID(),
                "old.png",
                "Old Name",
                "Old snack description",
                new BigDecimal("20.00"),
                new BigDecimal("8.00"),
                true
        );

        when(findSnackByIdOutputPort.findById(snackId)).thenReturn(Optional.of(existingSnack));

        // Act
        useCase.update(snackId, updateCase);

        // Assert
        verify(findSnackByIdOutputPort, times(1)).findById(snackId);
        verify(updateSnackOutput, times(1)).update(eq(snackId), any(SnackDomainEntity.class));
    }

    @Test
    void shouldThrowEntityNotFoundWhenSnackDoesNotExist() {
        // Arrange
        UUID snackId = UUID.randomUUID();
        UpdateSnackCase updateCase = new UpdateSnackCase(
                UUID.randomUUID(),
                "img.png",
                "Popcorn",
                "Tasty butter popcorn", // valid description
                new BigDecimal("22.00"),
                new BigDecimal("9.00"),
                true
        );

        when(findSnackByIdOutputPort.findById(snackId)).thenReturn(Optional.empty());

        // Act & Assert
        EntityNotFount ex = assertThrows(EntityNotFount.class, () -> useCase.update(snackId, updateCase));
        assertEquals("Sanck no encontrado para actualizar", ex.getMessage());

        verify(findSnackByIdOutputPort, times(1)).findById(snackId);
        verify(updateSnackOutput, never()).update(any(), any());
    }
}
