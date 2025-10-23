package com.codenbugs.tickes.snacks.application.ports.output;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.List;
import java.util.UUID;

public interface FindingAllByCinemaIdSnackOutputPort {
    List<SnackDomainEntity> findAllByCinemaId(UUID cinemaId);
}
