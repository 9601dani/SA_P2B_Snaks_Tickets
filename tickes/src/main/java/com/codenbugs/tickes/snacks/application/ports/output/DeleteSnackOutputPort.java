package com.codenbugs.tickes.snacks.application.ports.output;

import java.util.UUID;

public interface DeleteSnackOutputPort {
    void deleteById(UUID id);
}
