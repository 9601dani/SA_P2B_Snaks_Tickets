package com.codenbugs.tickes.snacks.application.ports.input;

import com.codenbugs.tickes.snacks.application.usecase.create.CreateSnackCase;
import jakarta.validation.Valid;

public interface CreateSnackInputPort {
        void create(@Valid CreateSnackCase snack);
}
