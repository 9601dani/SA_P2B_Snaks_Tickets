package com.codenbugs.tickes.snacks.domain.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.UUID;

@Setter
@Getter
public class SnackDomainEntity {
    private UUID id;
    private UUID cinemaId;
    private String imageurl;
    private String name;
    private BigDecimal price;
    private BigDecimal cost;
    private OffsetDateTime createdAt;
    private OffsetDateTime updatedAt;

    public SnackDomainEntity() {}

    public SnackDomainEntity(UUID id, UUID cinemaId, String imageurl, String name, BigDecimal price, BigDecimal cost) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.imageurl = imageurl;
        this.name = name;
        this.price = price;
        this.cost = cost;
    }

}
