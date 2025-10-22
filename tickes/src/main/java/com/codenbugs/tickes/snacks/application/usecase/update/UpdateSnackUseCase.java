package com.codenbugs.tickes.snacks.application.usecase.update;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacks.application.ports.input.UpdateSnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.FindSnackByIdOutputPort;
import com.codenbugs.tickes.snacks.application.ports.output.UpdateSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;

import java.util.UUID;

@UseCase
@Validated
@RequiredArgsConstructor
public class UpdateSnackUseCase implements UpdateSnackInputPort {

    private final UpdateSnackOutputPort updateSnackOutput;
    private final FindSnackByIdOutputPort findSnackByIdOutputPort;

    @Override
    public void update(UUID id, UpdateSnackCase snack) {
        SnackDomainEntity domain = snack.toDomain();

        if (findSnackByIdOutputPort.findById(id).isEmpty()){
            throw new EntityNotFount("Sanck no encontrado para actualizar");
        }

        updateSnackOutput.update(id, domain);

    }
}
