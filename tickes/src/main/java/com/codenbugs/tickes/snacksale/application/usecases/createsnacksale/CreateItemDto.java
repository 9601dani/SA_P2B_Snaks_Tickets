package com.codenbugs.tickes.snacksale.application.usecases.createsnacksale;

import com.codenbugs.tickes.snacksale.domain.ItemDomainEntity;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
public class CreateItemDto {
    UUID snackId;
    String snackName;
    Integer quantity;
    BigDecimal unitPrice;
    UUID promotionId;
    BigDecimal discountPercentage;

    public ItemDomainEntity toDomain(UUID snackSaleId){
        return new ItemDomainEntity(
                snackSaleId,
                snackId,
                snackName,
                quantity,
                unitPrice,
                promotionId,
                discountPercentage
        );
    }
}
