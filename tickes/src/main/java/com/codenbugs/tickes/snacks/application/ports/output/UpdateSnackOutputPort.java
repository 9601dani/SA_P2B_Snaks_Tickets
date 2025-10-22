package com.codenbugs.tickes.snacks.application.ports.output;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.UUID;

public interface UpdateSnackOutputPort {
    void update(UUID id, SnackDomainEntity snack);
}
