package com.codenbugs.tickes.snacks.application.usecase.listallsnacks;

import com.codenbugs.tickes.snacks.application.ports.output.FindingAllByCinemaIdSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ListAllSnackByCinemaIdUseCaseTest {
    private FindingAllByCinemaIdSnackOutputPort findingAllByCinemaIdSnackOutputPort;
    private ListAllSnackByCinemaIdUseCase listAllSnackByCinemaIdUseCase;

    @BeforeEach
    void setUp() {
        findingAllByCinemaIdSnackOutputPort = mock(FindingAllByCinemaIdSnackOutputPort.class);
        listAllSnackByCinemaIdUseCase = new ListAllSnackByCinemaIdUseCase(findingAllByCinemaIdSnackOutputPort);
    }

    @Test
    void shouldReturnListOfSnacksWhenFound() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        SnackDomainEntity snack1 = new SnackDomainEntity(
                cinemaId, "img1.png", "Popcorn", "Salty popcorn", new BigDecimal("25.00"), new BigDecimal("10.00"));
        SnackDomainEntity snack2 = new SnackDomainEntity(
                cinemaId, "img2.png", "Nachos", "Cheese nachos", new BigDecimal("30.00"), new BigDecimal("12.00"));
        List<SnackDomainEntity> expectedSnacks = List.of(snack1, snack2);

        when(findingAllByCinemaIdSnackOutputPort.findAllByCinemaId(cinemaId)).thenReturn(expectedSnacks);

        // Act
        List<SnackDomainEntity> result = listAllSnackByCinemaIdUseCase.listAllByCinemaId(cinemaId);

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        assertEquals(expectedSnacks, result);
        verify(findingAllByCinemaIdSnackOutputPort, times(1)).findAllByCinemaId(cinemaId);
    }

    @Test
    void shouldReturnEmptyListWhenNoSnacksFound() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        when(findingAllByCinemaIdSnackOutputPort.findAllByCinemaId(cinemaId)).thenReturn(List.of());

        // Act
        List<SnackDomainEntity> result = listAllSnackByCinemaIdUseCase.listAllByCinemaId(cinemaId);

        // Assert
        assertNotNull(result);
        assertTrue(result.isEmpty());
        verify(findingAllByCinemaIdSnackOutputPort, times(1)).findAllByCinemaId(cinemaId);
    }
}
