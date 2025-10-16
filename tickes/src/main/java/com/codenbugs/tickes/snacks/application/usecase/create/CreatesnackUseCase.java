package com.codenbugs.tickes.snacks.application.usecase.create;

import com.codenbugs.tickes.snacks.application.ports.input.CreatesnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.SavesnackOutputPort;
import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;
import com.codenbugs.tickes.snacks.infrastructure.outputadapter.event.SnackEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class CreatesnackUseCase implements CreatesnackInputPort {

    private final SavesnackOutputPort savesnackOutputPort;
    private final SnackEventPublisher eventPublisher;

    public CreatesnackUseCase(SavesnackOutputPort savesnackOutputPort, SnackEventPublisher eventPublisher) {
        this.savesnackOutputPort = savesnackOutputPort;
        this.eventPublisher = eventPublisher;
    }

    @Override
    public SnackDomainEntity create(SnackDomainEntity snack) {
        SnackDomainEntity saved = savesnackOutputPort.save(snack);
        // publish event
        eventPublisher.publishSnackCreatedEvent(saved);
        return saved;
    }
}
