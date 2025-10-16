package com.codenbugs.tickes.snacks.application.ports.input;

import java.util.UUID;

public interface DeletesnackInputPort {
    void delete(UUID id);
}
