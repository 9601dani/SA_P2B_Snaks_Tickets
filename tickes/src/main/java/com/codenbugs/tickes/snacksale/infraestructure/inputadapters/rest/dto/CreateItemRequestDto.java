package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto;

import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateItemDto;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
public class CreateItemRequestDto {
    UUID snackId;
    String snackName;
    Integer quantity;
    BigDecimal unitPrice;
    UUID promotionId;
    BigDecimal discountPercentage;

    public CreateItemDto toDto() {
        return new CreateItemDto(
                snackId,
                snackName,
                quantity,
                unitPrice,
                promotionId,
                discountPercentage
        );
    }
}
