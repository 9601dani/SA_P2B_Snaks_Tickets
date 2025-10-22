package com.codenbugs.tickes.snacks.application.ports.output;

import com.codenbugs.tickes.snacks.domain.model.SnackDomainEntity;

import java.util.List;

public interface FindingAllSnackOutputPort {
    List<SnackDomainEntity> findAll();
}
