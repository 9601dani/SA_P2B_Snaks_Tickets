package com.codenbugs.tickes.snacksale.application.usecase.updatestate;

import com.codenbugs.tickes.snacksale.application.inputports.FindingSnackSaleByIdInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.StoringSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.application.usecases.updatestate.UpdateStateDto;
import com.codenbugs.tickes.snacksale.application.usecases.updatestate.UptateStateUseCase;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class UptateStateUseCaseTest {
    private FindingSnackSaleByIdInputPort findPort;
    private StoringSnackSaleOutputPort storePort;
    private UptateStateUseCase useCase;

    @BeforeEach
    void setUp() {
        findPort = mock(FindingSnackSaleByIdInputPort.class);
        storePort = mock(StoringSnackSaleOutputPort.class);
        useCase = new UptateStateUseCase(findPort, storePort);
    }

    @Test
    void shouldUpdateSnackSaleStateSuccessfully() {
        // Arrange
        UUID saleId = UUID.randomUUID();
        SnacksSaleDomainEntity existingSale = new SnacksSaleDomainEntity(
                saleId,
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(100),
                SnackSaleStatus.PENDING_PAYMENT,
                List.of(),
                UUID.randomUUID()
        );
        UpdateStateDto dto = new UpdateStateDto(saleId, SnackSaleStatus.PAID);

        when(findPort.findById(saleId)).thenReturn(existingSale);
        when(storePort.save(existingSale)).thenReturn(existingSale);

        // Act
        SnacksSaleDomainEntity result = useCase.updateState(dto);

        // Assert
        assertThat(result.getStatus()).isEqualTo(SnackSaleStatus.PAID);
        verify(findPort).findById(saleId);
        verify(storePort).save(existingSale);
    }
}
