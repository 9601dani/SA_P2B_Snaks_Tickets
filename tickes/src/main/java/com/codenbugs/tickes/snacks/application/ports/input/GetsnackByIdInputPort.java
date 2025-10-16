package com.codenbugs.tickes.snacks.application.ports.input;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.UUID;

public interface GetsnackByIdInputPort {
    SnackDomainEntity getById(UUID id);
}
