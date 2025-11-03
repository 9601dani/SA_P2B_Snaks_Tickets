package com.codenbugs.tickes.snacksale.application.usecases.createsnacksale;

import com.codenbugs.tickes.snacksale.domain.ItemDomainEntity;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import lombok.Value;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Value
public class CreateSnackSaleDto {
    UUID cinemaId;
    UUID userId;
    BigDecimal totalPrice;
    List<CreateItemDto> items;
    UUID walletId;

    public SnacksSaleDomainEntity toDomain(UUID snackSaleId) {
        List<ItemDomainEntity> domainItems = items.stream()
                .map(item -> item.toDomain(snackSaleId))
                .collect(Collectors.toList());

        return new SnacksSaleDomainEntity(
                snackSaleId,
                cinemaId,
                userId,
                java.time.Instant.now(),
                totalPrice,
                SnackSaleStatus.PENDING_PAYMENT,
                domainItems,
                walletId
        );
    }
}
