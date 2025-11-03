package com.codenbugs.tickes.snacksale.application.outputports.persistence;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

import java.util.List;

public interface FindingAllSnackSaleOutputPort {
    List<SnacksSaleDomainEntity> findingAllSnackSale();
}
