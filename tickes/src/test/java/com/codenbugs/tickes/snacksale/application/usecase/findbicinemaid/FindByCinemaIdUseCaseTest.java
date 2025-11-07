package com.codenbugs.tickes.snacksale.application.usecase.findbicinemaid;

import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingSnackSaleByCinemaIdOutputPort;
import com.codenbugs.tickes.snacksale.application.usecases.findbycinemaid.FindByCinemaIdUseCase;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class FindByCinemaIdUseCaseTest {
    private FindingSnackSaleByCinemaIdOutputPort outputPort;
    private FindByCinemaIdUseCase useCase;

    @BeforeEach
    void setUp() {
        outputPort = mock(FindingSnackSaleByCinemaIdOutputPort.class);
        useCase = new FindByCinemaIdUseCase(outputPort);
    }

    @Test
    void shouldReturnListOfSnackSalesForCinema() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        UUID snackSaleId = UUID.randomUUID();
        SnacksSaleDomainEntity snackSale = new SnacksSaleDomainEntity(
                snackSaleId,
                cinemaId,
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(50.0),
                null,
                List.of(),
                UUID.randomUUID()
        );

        when(outputPort.findSnackSaleByCinemaId(cinemaId)).thenReturn(List.of(snackSale));

        // Act
        List<SnacksSaleDomainEntity> result = useCase.getAllSnacksSaleCinemaId(cinemaId);

        // Assert
        verify(outputPort).findSnackSaleByCinemaId(cinemaId);
        assertThat(result).isNotNull();
        assertThat(result).hasSize(1);
        assertThat(result.get(0)).isEqualTo(snackSale);
    }

    @Test
    void shouldReturnEmptyListIfNoSnackSalesFound() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        when(outputPort.findSnackSaleByCinemaId(cinemaId)).thenReturn(List.of());

        // Act
        List<SnacksSaleDomainEntity> result = useCase.getAllSnacksSaleCinemaId(cinemaId);

        // Assert
        verify(outputPort).findSnackSaleByCinemaId(cinemaId);
        assertThat(result).isEmpty();
    }
}
