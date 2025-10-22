package com.codenbugs.tickes.snacks.application.usecase.delete;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacks.application.ports.input.DeleteSnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.DeleteSnackOutputPort;
import lombok.RequiredArgsConstructor;

import java.util.UUID;

@UseCase
@RequiredArgsConstructor
public class DeleteSnackUseCase implements DeleteSnackInputPort {

    private final DeleteSnackOutputPort output;

    @Override
    public void delete(UUID id) {
        output.deleteById(id);
    }
}
