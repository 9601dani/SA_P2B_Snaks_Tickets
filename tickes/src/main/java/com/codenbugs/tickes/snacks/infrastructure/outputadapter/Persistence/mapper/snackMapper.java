package com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.mapper;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.Persistence.entity.snackDBEntity;

public class snackMapper {

    public static SnackDomainEntity toDomain(snackDBEntity e) {
        if (e == null) return null;
        SnackDomainEntity d = new SnackDomainEntity();
        d.setId(e.getId());
        d.setCinemaId(e.getCinemaId());
        d.setImageurl(e.getImageurl());
        d.setName(e.getName());
        d.setPrice(e.getPrice());
        d.setCost(e.getCost());
        d.setCreatedAt(e.getCreatedAt());
        d.setUpdatedAt(e.getUpdatedAt());
        return d;
    }

    public static snackDBEntity toEntity(SnackDomainEntity d) {
        if (d == null) return null;
        snackDBEntity e = new snackDBEntity();
        e.setId(d.getId());
        e.setCinemaId(d.getCinemaId());
        e.setImageurl(d.getImageurl());
        e.setName(d.getName());
        e.setPrice(d.getPrice());
        e.setCost(d.getCost());
        e.setCreatedAt(d.getCreatedAt());
        e.setUpdatedAt(d.getUpdatedAt());
        return e;
    }
}
