package com.codenbugs.tickes.snacksale.infraestructure.inputadapters.rest.dto;

import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateItemDto;
import com.codenbugs.tickes.snacksale.application.usecases.createsnacksale.CreateSnackSaleDto;
import lombok.Value;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

@Value
public class CreateSnackSaleRequestDto {
    UUID cinemaId;
    UUID userId;
    BigDecimal totalPrice;
    List<CreateItemRequestDto> items;
    UUID walletId;

    public CreateSnackSaleDto toDto(){
        List<CreateItemDto> domainItems = items.stream()
                .map(CreateItemRequestDto::toDto)
                .toList();

        return new CreateSnackSaleDto(
                cinemaId,
                userId,
                totalPrice,
                domainItems,
                walletId
        );

    }


}
