package com.codenbugs.tickes.snacks.domain.model;

import com.codenbugs.tickes.common.application.exception.InvalidPropertyEntityDomain;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.OffsetDateTime;
import java.util.UUID;

@Getter
public class SnackDomainEntity {
    private UUID id;
    private UUID cinemaId;
    private String imageUrl;
    private String name;
    private String description;
    private BigDecimal price;
    private BigDecimal cost;
    private boolean active;
    private Instant createdAt;
    private Instant updatedAt;

    public SnackDomainEntity() {}

    public SnackDomainEntity(UUID id, UUID cinemaId, String imageUrl, String name, String description, BigDecimal price, BigDecimal cost, boolean active, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.cinemaId = cinemaId;
        this.imageUrl = imageUrl;
        this.name = name;
        this.description = description;
        this.price = price;
        this.cost = cost;
        this.active = active;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public SnackDomainEntity(UUID cinemaId, String imageUrl, String name, String description, BigDecimal price, BigDecimal cost) {
        this.cinemaId = cinemaId;
        this.imageUrl = imageUrl;
        this.name = name;
        this.description = description;
        this.price = price;
        this.cost = cost;
        this.active = true;
        this.validate();
    }

    public SnackDomainEntity(UUID cinemaId, String imageUrl, String name, String description, BigDecimal price, BigDecimal cost, boolean active) {
        this.cinemaId = cinemaId;
        this.imageUrl = imageUrl;
        this.name = name;
        this.description = description;
        this.price = price;
        this.cost = cost;
        this.active = active;
        this.validate();
    }


    private void validate(){
        if (price == null || price.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPropertyEntityDomain("El precio debe ser mayor a cero");
        }

        if (cost == null || cost.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidPropertyEntityDomain("El precio debe ser mayor a cero");
        }

        if (this.name == null || this.name.length() <= 3) {
            throw new InvalidPropertyEntityDomain("El nombre del snack debe tener mas de 3 caracteres");
        }

        if (this.description == null || this.description.length() <= 10) {
            throw new InvalidPropertyEntityDomain("La descripcion del snack debe tener mas de 10 caracteres");
        }

    }
}
