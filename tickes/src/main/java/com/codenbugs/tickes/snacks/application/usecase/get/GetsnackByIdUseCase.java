package com.codenbugs.tickes.snacks.application.usecase.get;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacks.application.ports.input.GetSnackByIdInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.FindSnackByIdOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class GetsnackByIdUseCase implements GetSnackByIdInputPort {

    private final FindSnackByIdOutputPort output;


    @Override
    public SnackDomainEntity getById(UUID id) {
        return output.findById(id)
                .orElseThrow(() -> new EntityNotFount("Snack no encontrado con id: "+id));
    }
}
