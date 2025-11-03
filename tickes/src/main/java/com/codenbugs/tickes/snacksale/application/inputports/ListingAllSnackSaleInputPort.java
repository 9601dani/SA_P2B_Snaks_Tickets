package com.codenbugs.tickes.snacksale.application.inputports;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

import java.util.List;

public interface ListingAllSnackSaleInputPort {
    List<SnacksSaleDomainEntity> getAllSnacksSale();
}
