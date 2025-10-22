package com.codenbugs.tickes.snacks.application.usecase.create;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacks.application.ports.input.CreateSnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.SaveSnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.event.SnackEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.annotation.Validated;

@UseCase
@Validated
@RequiredArgsConstructor
public class CreateSnackUseCase implements CreateSnackInputPort {

    private final SaveSnackOutputPort savesnackOutputPort;

    @Override
    @Transactional
    public void create(CreateSnackCase snack) {
        SnackDomainEntity snackDomain = snack.toDomain();

        // TODO: validaciones, nombre iguales, existencia de cinema by id

        savesnackOutputPort.save(snackDomain);
    }
}
