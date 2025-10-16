package com.codenbugs.tickes.snacks.application.ports.output;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

public interface UpdatesnackOutputPort {
    SnackDomainEntity update(SnackDomainEntity snack);
}
