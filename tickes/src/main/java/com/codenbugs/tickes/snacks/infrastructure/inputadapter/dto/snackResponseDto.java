package com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Setter
@Getter
public class snackResponseDto {
    private UUID id;
    private UUID cinemaId;
    private String imageurl;
    private String name;
    private BigDecimal price;
    private BigDecimal cost;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

}
