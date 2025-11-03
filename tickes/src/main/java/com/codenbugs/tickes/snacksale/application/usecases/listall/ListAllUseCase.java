package com.codenbugs.tickes.snacksale.application.usecases.listall;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacksale.application.inputports.ListingAllSnackSaleInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingAllSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;

@UseCase
public class ListAllUseCase implements ListingAllSnackSaleInputPort {

    private final FindingAllSnackSaleOutputPort findingAllSnackSaleOutputPort;

    @Autowired
    public ListAllUseCase(FindingAllSnackSaleOutputPort findingAllSnackSaleOutputPort) {
        this.findingAllSnackSaleOutputPort = findingAllSnackSaleOutputPort;
    }

    @Override
    public List<SnacksSaleDomainEntity> getAllSnacksSale() {
        return this.findingAllSnackSaleOutputPort.findingAllSnackSale();
    }
}
