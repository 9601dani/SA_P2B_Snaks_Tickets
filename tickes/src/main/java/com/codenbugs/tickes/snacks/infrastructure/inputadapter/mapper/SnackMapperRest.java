package com.codenbugs.tickes.snacks.infrastructure.inputadapter.mapper;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.SnackResponseDto;
import org.springframework.stereotype.Component;

@Component
public class SnackMapperRest {

    public SnackResponseDto toResponse(SnackDomainEntity d) {
        if (d == null) {
            return null;
        }

        return SnackResponseDto.builder()
                .id(d.getId())
                .cinemaId(d.getCinemaId())
                .imageUrl(d.getImageUrl())
                .name(d.getName())
                .price(d.getPrice())
                .cost(d.getCost())
                .description(d.getDescription())
                .active(d.isActive())
                .createdAt(d.getCreatedAt())
                .updatedAt(d.getUpdatedAt())
                .build();
    }
}
