package com.codenbugs.tickes.snacks.application.usecase.create;


import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import lombok.AllArgsConstructor;
import lombok.Value;

import java.math.BigDecimal;
import java.util.UUID;

@Value
@AllArgsConstructor
public class CreateSnackCase {
    UUID cinemaId;
    String imageUrl;
    String name;
    String description;
    BigDecimal price;
    BigDecimal cost;

    public SnackDomainEntity toDomain() {
        return  new SnackDomainEntity(cinemaId, imageUrl, name, description, price, cost);
    }
}
