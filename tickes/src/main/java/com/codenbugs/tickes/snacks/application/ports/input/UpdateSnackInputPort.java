package com.codenbugs.tickes.snacks.application.ports.input;

import com.codenbugs.tickes.snacks.application.usecase.update.UpdateSnackCase;

import java.util.UUID;

public interface UpdateSnackInputPort {
    void update(UUID id, UpdateSnackCase snack);
}
