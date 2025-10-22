package com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto;

import com.codenbugs.tickes.snacks.application.usecase.update.UpdateSnackCase;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;

import java.math.BigDecimal;
import java.util.UUID;

@Builder(toBuilder = true)
public record SnackUpdateRequestDto(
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
        BigDecimal cost,

        boolean active
) {

    public UpdateSnackCase toCase(){
        return  new UpdateSnackCase(cinemaId, imageUrl, name, description, price, cost, active);
    }


}
