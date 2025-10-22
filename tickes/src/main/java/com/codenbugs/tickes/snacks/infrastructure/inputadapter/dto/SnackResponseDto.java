package com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto;

import lombok.Builder;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Builder(toBuilder = true)
public class SnackResponseDto {
    private UUID id;
    private UUID cinemaId;
    private String imageUrl;
    private String name;
    private BigDecimal price;
    private BigDecimal cost;
    private String description;
    private Boolean active;
    private Instant createdAt;
    private Instant updatedAt;

}
