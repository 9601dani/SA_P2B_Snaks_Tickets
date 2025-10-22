package com.codenbugs.tickes.snacks.application.ports.output;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.Optional;
import java.util.UUID;

public interface FindSnackByIdOutputPort {
    Optional<SnackDomainEntity> findById(UUID id);
}
