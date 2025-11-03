package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto;

import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import lombok.Value;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Value
public class SnackSaleReponseDto {
    UUID id;
    UUID cinemaId;
    UUID userId;
    Instant purchaseDate;
    BigDecimal totalPrice;
    SnackSaleStatus status;
    List<ItemResponseDto> items;

    public static SnackSaleReponseDto fromDomain(SnacksSaleDomainEntity entity){
        return new SnackSaleReponseDto(
                entity.getId(),
                entity.getCinemaId(),
                entity.getUserId(),
                entity.getPurchaseDate(),
                entity.getTotalPrice(),
                entity.getStatus(),
                entity.getItems()
                        .stream().map(ItemResponseDto::fromDomain).toList()
        );
    }
}
