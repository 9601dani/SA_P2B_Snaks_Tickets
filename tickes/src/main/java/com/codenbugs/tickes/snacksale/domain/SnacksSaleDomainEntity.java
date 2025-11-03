package com.codenbugs.tickes.snacksale.domain;

import com.codenbugs.tickes.common.application.annotations.DomainEntity;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@DomainEntity
@Getter
public class SnacksSaleDomainEntity {
    private UUID id;
    private final UUID cinemaId;
    private final UUID userId;
    private final Instant purchaseDate;
    private final BigDecimal totalPrice;
    @Setter
    private SnackSaleStatus status;
    private final List<ItemDomainEntity> items;

    @Setter UUID walletId;

    public SnacksSaleDomainEntity(UUID cinemaId, UUID userId, Instant purchaseDate, BigDecimal totalPrice, SnackSaleStatus status, List<ItemDomainEntity> items, UUID walletId) {
        this.cinemaId = cinemaId;
        this.userId = userId;
        this.purchaseDate = purchaseDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.items = items;
        this.walletId = walletId;
    }

    public SnacksSaleDomainEntity(UUID id, UUID cinemaId, UUID userId, Instant purchaseDate, BigDecimal totalPrice, SnackSaleStatus status, List<ItemDomainEntity> items) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.userId = userId;
        this.purchaseDate = purchaseDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.items = items;
    }

    public SnacksSaleDomainEntity(UUID id, UUID cinemaId, UUID userId, Instant purchaseDate, BigDecimal totalPrice, SnackSaleStatus status, List<ItemDomainEntity> items, UUID walletId) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.userId = userId;
        this.purchaseDate = purchaseDate;
        this.totalPrice = totalPrice;
        this.status = status;
        this.items = items;
        this.walletId = walletId;
    }
}
