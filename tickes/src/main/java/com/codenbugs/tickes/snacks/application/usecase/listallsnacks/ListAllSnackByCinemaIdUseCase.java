package com.codenbugs.tickes.snacks.application.usecase.listallsnacks;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacks.application.ports.input.ListAllSnackByCinemaIdInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.FindingAllByCinemaIdSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class ListAllSnackByCinemaIdUseCase implements ListAllSnackByCinemaIdInputPort {

    private final FindingAllByCinemaIdSnackOutputPort findingAllByCinemaIdSnackOutputPort;

    @Override
    public List<SnackDomainEntity> listAllByCinemaId(UUID cinemaId) {
        return findingAllByCinemaIdSnackOutputPort.findAllByCinemaId(cinemaId);
    }
}
