package com.codenbugs.tickes.snacksale.application.outputports.persistence;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

public interface StoringSnackSaleOutputPort {
    SnacksSaleDomainEntity save (SnacksSaleDomainEntity entity);
}
