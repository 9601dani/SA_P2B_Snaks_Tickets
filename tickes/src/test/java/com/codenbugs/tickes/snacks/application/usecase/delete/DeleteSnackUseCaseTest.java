package com.codenbugs.tickes.snacks.application.usecase.delete;

import com.codenbugs.tickes.snacks.application.ports.output.DeleteSnackOutputPort;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class DeleteSnackUseCaseTest {
    private DeleteSnackOutputPort deleteSnackOutputPort;
    private DeleteSnackUseCase deleteSnackUseCase;

    @BeforeEach
    void setUp() {
        deleteSnackOutputPort = mock(DeleteSnackOutputPort.class);
        deleteSnackUseCase = new DeleteSnackUseCase(deleteSnackOutputPort);
    }

    @Test
    void shouldCallDeleteByIdWithCorrectId() {
        // Arrange
        UUID snackId = UUID.randomUUID();

        // Act
        deleteSnackUseCase.delete(snackId);

        // Assert
        verify(deleteSnackOutputPort, times(1)).deleteById(snackId);
    }

    @Test
    void shouldNotThrowWhenDeleteIsSuccessful() {
        // Arrange
        UUID snackId = UUID.randomUUID();

        // Act + Assert
        assertDoesNotThrow(() -> deleteSnackUseCase.delete(snackId));
        verify(deleteSnackOutputPort).deleteById(snackId);
    }

    @Test
    void shouldPropagateExceptionWhenDeleteFails() {
        // Arrange
        UUID snackId = UUID.randomUUID();
        doThrow(new RuntimeException("Database error")).when(deleteSnackOutputPort).deleteById(snackId);

        // Act + Assert
        assertThrows(RuntimeException.class, () -> deleteSnackUseCase.delete(snackId));
        verify(deleteSnackOutputPort).deleteById(snackId);
    }
}
