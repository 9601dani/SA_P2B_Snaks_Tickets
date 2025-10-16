package com.codenbugs.tickes.snacks.application.usecase.update;

import com.codenbugs.tickes.snacks.application.ports.input.UpdatesnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.UpdatesnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import org.springframework.stereotype.Service;

@Service
public class UpdatesnackUseCase implements UpdatesnackInputPort {

    private final UpdatesnackOutputPort output;

    public UpdatesnackUseCase(UpdatesnackOutputPort output) {
        this.output = output;
    }

    @Override
    public SnackDomainEntity update(SnackDomainEntity snack) {
        return output.update(snack);
    }
}
