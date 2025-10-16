package com.codenbugs.tickes.snacks.application.ports.input;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.List;

public interface ListAllsnackInputPort {
    List<SnackDomainEntity> listAll();
}
