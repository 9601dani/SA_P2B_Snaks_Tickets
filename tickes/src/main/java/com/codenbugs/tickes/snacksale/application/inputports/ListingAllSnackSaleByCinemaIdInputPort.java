package com.codenbugs.tickes.snacksale.application.inputports;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

import java.util.List;
import java.util.UUID;

public interface ListingAllSnackSaleByCinemaIdInputPort {
    List<SnacksSaleDomainEntity> getAllSnacksSaleCinemaId(UUID cinemaId);
}
