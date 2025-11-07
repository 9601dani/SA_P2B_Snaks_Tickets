package com.codenbugs.tickes.snacksale.application.usecase.createsnacksale;

import com.codenbugs.tickes.snacksale.application.outputports.events.PaySnackTicketEventPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.StoringSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateItemDto;
import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateSnackSaleDto;
import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateSnackSaleUseCase;
import com.codenbugs.tickes.snacksale.domain.ItemDomainEntity;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

public class CreateSnackSaleUseCaseTest {
    private StoringSnackSaleOutputPort storingSnackSaleOutputPort;
    private PaySnackTicketEventPort paySnackTicketEventPort;
    private CreateSnackSaleUseCase useCase;

    @BeforeEach
    void setUp() {
        storingSnackSaleOutputPort = mock(StoringSnackSaleOutputPort.class);
        paySnackTicketEventPort = mock(PaySnackTicketEventPort.class);
        useCase = new CreateSnackSaleUseCase(storingSnackSaleOutputPort, paySnackTicketEventPort);
    }

    @Test
    void shouldCreateSnackSaleSuccessfullyAndSendEvent() {
        // Arrange
        UUID cinemaId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID walletId = UUID.randomUUID();

        CreateItemDto itemDto = new CreateItemDto(
                UUID.randomUUID(), "Popcorn", 2, BigDecimal.valueOf(10.0), null, BigDecimal.ZERO
        );

        CreateSnackSaleDto dto = new CreateSnackSaleDto(
                cinemaId,
                userId,
                BigDecimal.valueOf(20.0),
                List.of(itemDto),
                walletId
        );

        SnacksSaleDomainEntity generatedDomain = dto.toDomain(UUID.randomUUID());
        SnacksSaleDomainEntity savedDomain = new SnacksSaleDomainEntity(
                generatedDomain.getId(),
                cinemaId,
                userId,
                generatedDomain.getPurchaseDate(),
                generatedDomain.getTotalPrice(),
                SnackSaleStatus.PENDING_PAYMENT,
                generatedDomain.getItems(),
                walletId
        );

        when(storingSnackSaleOutputPort.save(any())).thenReturn(savedDomain);

        // Act
        SnacksSaleDomainEntity result = useCase.create(dto);

        // Assert
        verify(storingSnackSaleOutputPort).save(any(SnacksSaleDomainEntity.class));
        verify(paySnackTicketEventPort).paySnackSaleEvent(savedDomain, savedDomain.getId());

        assertThat(result).isNotNull();
        assertThat(result.getTotalPrice()).isEqualTo(BigDecimal.valueOf(20.0));
        assertThat(result.getStatus()).isEqualTo(SnackSaleStatus.PENDING_PAYMENT);
        assertThat(result.getWalletId()).isEqualTo(walletId);
    }

    @Test
    void shouldHandleExceptionWhenEventFails() {
        // Arrange
        CreateItemDto itemDto = new CreateItemDto(
                UUID.randomUUID(), "Nachos", 1, BigDecimal.valueOf(8.0), null, BigDecimal.ZERO
        );

        UUID cinemaId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID walletId = UUID.randomUUID();

        CreateSnackSaleDto dto = new CreateSnackSaleDto(
                cinemaId,
                userId,
                BigDecimal.valueOf(8.0),
                List.of(itemDto),
                walletId
        );

        SnacksSaleDomainEntity domain = dto.toDomain(UUID.randomUUID());
        when(storingSnackSaleOutputPort.save(any())).thenReturn(domain);

        doThrow(new RuntimeException("Connection failed"))
                .when(paySnackTicketEventPort)
                .paySnackSaleEvent(any(), any());

        // Act
        SnacksSaleDomainEntity result = useCase.create(dto);

        // Assert
        verify(storingSnackSaleOutputPort).save(any(SnacksSaleDomainEntity.class));
        verify(paySnackTicketEventPort).paySnackSaleEvent(domain, domain.getId());
        assertThat(result).isNotNull();
    }
}
