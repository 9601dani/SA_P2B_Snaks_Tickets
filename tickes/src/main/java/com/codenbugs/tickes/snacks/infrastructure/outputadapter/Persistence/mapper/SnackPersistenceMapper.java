package com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.mapper;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.snackDBEntity;
import org.springframework.stereotype.Component;

@Component
public class SnackPersistenceMapper {

    public SnackDomainEntity toDomain(snackDBEntity e) {
        if (e == null) return null;

        return new SnackDomainEntity(e.getId(),
                e.getCinemaId(),
                e.getImageUrl(),
                e.getName(),
                e.getDescription(),
                e.getPrice(),
                e.getCost(),
                e.isActive(),
                e.getCreatedAt(),
                e.getUpdatedAt());
    }

    public snackDBEntity toEntity(SnackDomainEntity d) {
        if (d == null) return null;

        return snackDBEntity.builder()
                .cinemaId(d.getCinemaId())
                .imageUrl(d.getImageUrl())
                .name(d.getName())
                .description(d.getDescription())
                .price(d.getPrice())
                .cost(d.getCost())
                .active(d.isActive())
                .build();
    }
}
