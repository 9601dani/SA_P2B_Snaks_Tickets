package com.codenbugs.tickes.snacksale.application.usecases.findbyuserid;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.application.inputports.ListingAllSnackSaleByUserIdInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingSnackSaleByUserIdOutputPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.UUID;

@UseCase
public class FindByUserIdUseCase implements ListingAllSnackSaleByUserIdInputPort {

    private final FindingSnackSaleByUserIdOutputPort findingSnackSaleByUserId;

    @Autowired
    public FindByUserIdUseCase(FindingSnackSaleByUserIdOutputPort findingSnackSaleByUserId) {
        this.findingSnackSaleByUserId = findingSnackSaleByUserId;
    }

    @Override
    public List<SnacksSaleDomainEntity> getAllSnacksSaleByUserId(UUID userId) {
        return this.findingSnackSaleByUserId.findSnackSaleByUserId(userId);
    }
}
