package com.codenbugs.tickes.snacks.application.usecase.get;

import com.codenbugs.tickes.snacks.application.ports.input.GetsnackByIdInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.FindsnackByIdOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class GetsnackByIdUseCase implements GetsnackByIdInputPort {

    private final FindsnackByIdOutputPort output;

    public GetsnackByIdUseCase(FindsnackByIdOutputPort output) {
        this.output = output;
    }

    @Override
    public SnackDomainEntity getById(UUID id) {
        return output.findById(id).orElse(null);
    }
}
