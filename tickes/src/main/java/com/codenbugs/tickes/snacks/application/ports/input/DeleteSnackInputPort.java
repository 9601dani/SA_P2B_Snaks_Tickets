package com.codenbugs.tickes.snacks.application.ports.input;

import java.util.UUID;

public interface DeleteSnackInputPort {
    void delete(UUID id);
}
