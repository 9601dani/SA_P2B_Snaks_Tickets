package com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Setter
@Getter
public class snackRequestDto {
    @NotNull
    private UUID cinemaId;
    @NotNull
    private String imageurl;
    @NotNull
    private String name;
    @NotNull
    private BigDecimal price;
    @NotNull
    private BigDecimal cost;
}
