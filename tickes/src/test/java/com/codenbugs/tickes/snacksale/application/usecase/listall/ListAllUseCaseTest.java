package com.codenbugs.tickes.snacksale.application.usecase.listall;

import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingAllSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.application.usecases.listall.ListAllUseCase;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class ListAllUseCaseTest {
    private FindingAllSnackSaleOutputPort outputPort;
    private ListAllUseCase useCase;

    @BeforeEach
    void setUp() {
        outputPort = mock(FindingAllSnackSaleOutputPort.class);
        useCase = new ListAllUseCase(outputPort);
    }

    @Test
    void shouldReturnAllSnackSales() {
        // Arrange
        SnacksSaleDomainEntity sale1 = new SnacksSaleDomainEntity(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(50.0),
                null,
                List.of(),
                UUID.randomUUID()
        );
        SnacksSaleDomainEntity sale2 = new SnacksSaleDomainEntity(
                UUID.randomUUID(),
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(75.0),
                null,
                List.of(),
                UUID.randomUUID()
        );

        when(outputPort.findingAllSnackSale()).thenReturn(List.of(sale1, sale2));

        // Act
        List<SnacksSaleDomainEntity> result = useCase.getAllSnacksSale();

        // Assert
        verify(outputPort).findingAllSnackSale();
        assertThat(result).containsExactly(sale1, sale2);
    }

    @Test
    void shouldReturnEmptyListWhenNoSnackSalesExist() {
        // Arrange
        when(outputPort.findingAllSnackSale()).thenReturn(List.of());

        // Act
        List<SnacksSaleDomainEntity> result = useCase.getAllSnacksSale();

        // Assert
        verify(outputPort).findingAllSnackSale();
        assertThat(result).isEmpty();
    }
}
