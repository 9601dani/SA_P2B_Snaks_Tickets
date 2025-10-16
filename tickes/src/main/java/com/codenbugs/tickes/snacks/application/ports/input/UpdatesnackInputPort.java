package com.codenbugs.tickes.snacks.application.ports.input;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

public interface UpdatesnackInputPort {
    SnackDomainEntity update(SnackDomainEntity snack);
}
