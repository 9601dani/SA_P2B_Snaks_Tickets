package com.codenbugs.tickes.snacksale.application.outputports.persistence;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindingSnackSaleByIdOutputPort {
    SnacksSaleDomainEntity findById(UUID id);
}
