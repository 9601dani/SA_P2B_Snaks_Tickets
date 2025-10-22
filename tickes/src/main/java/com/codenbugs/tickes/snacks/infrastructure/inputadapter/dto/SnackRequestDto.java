package com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto;

import com.codenbugs.tickes.snacks.application.usecase.create.CreateSnackCase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record SnackRequestDto(
        @NotNull
        UUID cinemaId,

        @NotBlank
        String imageUrl,

        @NotBlank
        String name,

        @NotBlank
        String description,

        @PositiveOrZero
        BigDecimal price,

        @PositiveOrZero
        BigDecimal cost
) {

    public CreateSnackCase toCase(){
        return  new CreateSnackCase(cinemaId, imageUrl, name, description, price, cost);
    }


}
