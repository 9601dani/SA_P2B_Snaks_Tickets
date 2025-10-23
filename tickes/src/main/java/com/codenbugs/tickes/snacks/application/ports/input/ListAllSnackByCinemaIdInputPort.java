package com.codenbugs.tickes.snacks.application.ports.input;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListAllSnackByCinemaIdInputPort {
    List<SnackDomainEntity> listAllByCinemaId(UUID cinemaId);
}
