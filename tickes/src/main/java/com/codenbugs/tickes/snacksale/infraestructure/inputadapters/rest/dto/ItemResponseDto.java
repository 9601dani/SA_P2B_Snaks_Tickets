package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto;

import com.codenbugs.tickes.snacksale.domain.ItemDomainEntity;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
public class ItemResponseDto {
    UUID id;
    UUID snackSale;
    UUID snackId;
    String snackName;
    Integer quantity;
    BigDecimal unitPrice;
    UUID promotionId;
    BigDecimal discountPercentage;
    BigDecimal unitPriceTotal;

    public static ItemResponseDto fromDomain(ItemDomainEntity entity) {
        return new ItemResponseDto(
                entity.getId(),
                entity.getSnackSale(),
                entity.getSnackId(),
                entity.getSnackName(),
                entity.getQuantity(),
                entity.getUnitPrice(),
                entity.getPromotionId(),
                entity.getDiscountPercentage(),
                entity.getUnitPrice()
        );
    }
}
