package com.codenbugs.tickes.snacksale.application.usecase.findbyid;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingAllSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.application.usecases.findbyid.FindByIdUseCase;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

public class FindByIdUseCaseTest {
    private FindingAllSnackSaleOutputPort outputPort;
    private FindByIdUseCase useCase;

    @BeforeEach
    void setUp() {
        outputPort = mock(FindingAllSnackSaleOutputPort.class);
        useCase = new FindByIdUseCase(outputPort);
    }

    @Test
    void shouldReturnSnackSaleWhenIdExists() {
        // Arrange
        UUID id = UUID.randomUUID();
        SnacksSaleDomainEntity snackSale = new SnacksSaleDomainEntity(
                id,
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(50.0),
                null,
                List.of(),
                UUID.randomUUID()
        );

        when(outputPort.findingAllSnackSale()).thenReturn(List.of(snackSale));

        // Act
        SnacksSaleDomainEntity result = useCase.findById(id);

        // Assert
        verify(outputPort).findingAllSnackSale();
        assertThat(result).isEqualTo(snackSale);
    }

    @Test
    void shouldThrowEntityNotFountWhenIdDoesNotExist() {
        // Arrange
        UUID id = UUID.randomUUID();
        when(outputPort.findingAllSnackSale()).thenReturn(List.of());

        // Act & Assert
        EntityNotFount exception = assertThrows(EntityNotFount.class, () -> useCase.findById(id));
        assertThat(exception.getMessage()).isEqualTo("No se encontro las orden");
        verify(outputPort).findingAllSnackSale();
    }
}
