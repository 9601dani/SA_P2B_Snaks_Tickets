package com.codenbugs.tickes.snacks.application.ports.output;

import java.util.UUID;

public interface DeletesnackOutputPort {
    void deleteById(UUID id);
}
