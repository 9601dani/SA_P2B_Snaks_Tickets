package com.codenbugs.tickes.snacks.application.ports.factory;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

public class snackFactory {
    public static SnackDomainEntity create(java.util.UUID cinemaId, String imageurl,String name, java.math.BigDecimal price, java.math.BigDecimal cost) {
        SnackDomainEntity d = new SnackDomainEntity();
        d.setCinemaId(cinemaId);
        d.setImageurl(imageurl);
        d.setName(name);
        d.setPrice(price);
        d.setCost(cost);
        return d;
    }
}
