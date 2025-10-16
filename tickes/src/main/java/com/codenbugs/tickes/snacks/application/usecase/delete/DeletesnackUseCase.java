package com.codenbugs.tickes.snacks.application.usecase.delete;

import com.codenbugs.tickes.snacks.application.ports.input.DeletesnackInputPort;
import com.codenbugs.tickes.snacks.application.ports.output.DeletesnackOutputPort;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class DeletesnackUseCase implements DeletesnackInputPort {

    private final DeletesnackOutputPort output;

    public DeletesnackUseCase(DeletesnackOutputPort output) {
        this.output = output;
    }

    @Override
    public void delete(UUID id) {
        output.deleteById(id);
    }
}
