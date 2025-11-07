package com.codenbugs.tickes.snacks.application.usecase.listallsnacks;

import com.codenbugs.tickes.snacks.application.ports.output.FindingAllSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ListAllSnackUseCaseTest {
    private FindingAllSnackOutputPort output;
    private ListAllSnackUseCase useCase;

    @BeforeEach
    void setUp() {
        output = mock(FindingAllSnackOutputPort.class);
        useCase = new ListAllSnackUseCase(output);
    }

    @Test
    void shouldReturnListOfSnacksWhenFound() {
        // Arrange
        SnackDomainEntity snack1 = new SnackDomainEntity(
                UUID.randomUUID(), "img1.png", "Popcorn", "Delicious butter popcorn", new BigDecimal("20.00"), new BigDecimal("8.00"));
        SnackDomainEntity snack2 = new SnackDomainEntity(
                UUID.randomUUID(), "img2.png", "Soda", "Refreshing cold beverage", new BigDecimal("15.00"), new BigDecimal("5.00"));
        List<SnackDomainEntity> expected = List.of(snack1, snack2);

        when(output.findAll()).thenReturn(expected);

        // Act
        List<SnackDomainEntity> result = useCase.listAll();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(expected, result);
        verify(output, times(1)).findAll();
    }

    @Test
    void shouldReturnEmptyListWhenNoSnacksFound() {
        // Arrange
        when(output.findAll()).thenReturn(List.of());

        // Act
        List<SnackDomainEntity> result = useCase.listAll();

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(output, times(1)).findAll();
    }
}
