package com.codenbugs.tickes.snacksale.application.usecases.findbycinemaid;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.application.inputports.ListingAllSnackSaleByCinemaIdInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingSnackSaleByCinemaIdOutputPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class FindByCinemaIdUseCase implements ListingAllSnackSaleByCinemaIdInputPort {
    private final FindingSnackSaleByCinemaIdOutputPort findingSnackSaleByCinemaIdOutputPort;

    @Autowired
    public FindByCinemaIdUseCase(FindingSnackSaleByCinemaIdOutputPort findingSnackSaleByCinemaIdOutputPort) {
        this.findingSnackSaleByCinemaIdOutputPort = findingSnackSaleByCinemaIdOutputPort;
    }


    @Override
    public List<SnacksSaleDomainEntity> getAllSnacksSaleCinemaId(UUID cinemaId) {
        return this.findingSnackSaleByCinemaIdOutputPort.findSnackSaleByCinemaId(cinemaId);
    }
}
