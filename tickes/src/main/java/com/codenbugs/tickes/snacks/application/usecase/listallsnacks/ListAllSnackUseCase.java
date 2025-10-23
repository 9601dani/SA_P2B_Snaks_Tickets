package com.codenbugs.tickes.snacks.application.usecase.listallsnacks;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacks.application.ports.input.ListAllSnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.FindingAllSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.List;

@UseCase
@RequiredArgsConstructor
public class ListAllSnackUseCase implements ListAllSnackInputPort {

    private final FindingAllSnackOutputPort output;

    @Override
    public List<SnackDomainEntity> listAll() {
        return output.findAll();
    }
}
