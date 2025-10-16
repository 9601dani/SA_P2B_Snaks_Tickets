package com.codenbugs.tickes.snacks.application.ports.output;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

public interface SavesnackOutputPort {
    SnackDomainEntity save(SnackDomainEntity snack);
}
