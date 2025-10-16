package com.codenbugs.tickes.snacks.infrastructure.inputadapter.mapper;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.snackRequestDto;
import com.codenbugs.tickes.snacks.infrastructure.inputadapter.dto.snackResponseDto;

public class snackMapperRest {

    public static SnackDomainEntity toDomain(snackRequestDto dto) {
        SnackDomainEntity d = new SnackDomainEntity();
        d.setCinemaId(dto.getCinemaId());
        d.setImageurl(dto.getImageurl());
        d.setName(dto.getName());
        d.setPrice(dto.getPrice());
        d.setCost(dto.getCost());
        return d;
    }

    public static snackResponseDto toResponse(SnackDomainEntity d) {
        snackResponseDto r = new snackResponseDto();
        r.setId(d.getId());
        r.setCinemaId(d.getCinemaId());
        r.setImageurl(d.getImageurl());
        r.setName(d.getName());
        r.setPrice(d.getPrice());
        r.setCost(d.getCost());
        r.setCreatedAt(d.getCreatedAt());
        r.setUpdatedAt(d.getUpdatedAt());
        return r;
    }
}
