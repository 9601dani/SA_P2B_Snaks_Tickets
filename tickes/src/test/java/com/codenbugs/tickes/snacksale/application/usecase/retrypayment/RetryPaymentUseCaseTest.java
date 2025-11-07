package com.codenbugs.tickes.snacksale.application.usecase.retrypayment;

import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.application.outputports.events.PaySnackTicketEventPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.StoringSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingSnackSaleByIdOutputPort;
import com.codenbugs.tickes.snacksale.application.usecases.retrypayment.RetryPaymentUseCase;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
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

public class RetryPaymentUseCaseTest {
    private FindingSnackSaleByIdOutputPort findPort;
    private PaySnackTicketEventPort payEventPort;
    private StoringSnackSaleOutputPort storePort;
    private RetryPaymentUseCase useCase;

    @BeforeEach
    void setUp() {
        findPort = mock(FindingSnackSaleByIdOutputPort.class);
        payEventPort = mock(PaySnackTicketEventPort.class);
        storePort = mock(StoringSnackSaleOutputPort.class);
        useCase = new RetryPaymentUseCase(findPort, payEventPort, storePort);
    }

    @Test
    void shouldRetryPaymentSuccessfully() {
        // Arrange
        UUID saleId = UUID.randomUUID();
        UUID walletId = UUID.randomUUID();
        SnacksSaleDomainEntity existingSale = new SnacksSaleDomainEntity(
                saleId,
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(50),
                SnackSaleStatus.REJECTED,
                List.of(),
                null
        );

        when(findPort.findById(saleId)).thenReturn(existingSale);
        when(storePort.save(existingSale)).thenReturn(existingSale);

        // Act
        SnacksSaleDomainEntity result = useCase.retryPayment(saleId, walletId);

        // Assert
        assertThat(result.getStatus()).isEqualTo(SnackSaleStatus.PENDING_PAYMENT);
        assertThat(result.getWalletId()).isEqualTo(walletId);
        verify(findPort).findById(saleId);
        verify(storePort).save(existingSale);
        verify(payEventPort).paySnackSaleEvent(existingSale, saleId);
    }

    @Test
    void shouldThrowWhenSnackSaleNotFound() {
        // Arrange
        UUID saleId = UUID.randomUUID();
        when(findPort.findById(saleId)).thenReturn(null);

        // Act & Assert
        EntityNotFount exception = assertThrows(EntityNotFount.class, () -> useCase.retryPayment(saleId, UUID.randomUUID()));
        assertThat(exception.getMessage()).isEqualTo("No se encontro la orden");
        verify(findPort).findById(saleId);
        verifyNoInteractions(storePort, payEventPort);
    }

    @Test
    void shouldHandleEventExceptionGracefully() {
        // Arrange
        UUID saleId = UUID.randomUUID();
        UUID walletId = UUID.randomUUID();
        SnacksSaleDomainEntity existingSale = new SnacksSaleDomainEntity(
                saleId,
                UUID.randomUUID(),
                UUID.randomUUID(),
                Instant.now(),
                BigDecimal.valueOf(50),
                SnackSaleStatus.REJECTED,
                List.of(),
                null
        );

        when(findPort.findById(saleId)).thenReturn(existingSale);
        when(storePort.save(existingSale)).thenReturn(existingSale);
        doThrow(new RuntimeException("Event error")).when(payEventPort).paySnackSaleEvent(existingSale, saleId);

        // Act
        SnacksSaleDomainEntity result = useCase.retryPayment(saleId, walletId);

        // Assert
        assertThat(result.getStatus()).isEqualTo(SnackSaleStatus.PENDING_PAYMENT);
        assertThat(result.getWalletId()).isEqualTo(walletId);
        verify(findPort).findById(saleId);
        verify(storePort).save(existingSale);
        verify(payEventPort).paySnackSaleEvent(existingSale, saleId);
    }
}
