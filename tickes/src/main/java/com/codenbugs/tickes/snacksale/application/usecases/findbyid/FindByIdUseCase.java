package com.codenbugs.tickes.snacksale.application.usecases.findbyid;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.application.inputports.FindingSnackSaleByIdInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingAllSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@UseCase
public class FindByIdUseCase implements FindingSnackSaleByIdInputPort {
    private final FindingAllSnackSaleOutputPort findingAllSnackSaleOutputPort;

    @Autowired
    public FindByIdUseCase(FindingAllSnackSaleOutputPort findingAllSnackSaleOutputPort) {
        this.findingAllSnackSaleOutputPort = findingAllSnackSaleOutputPort;
    }

    @Override
    public SnacksSaleDomainEntity findById(UUID id) {
        return this.findingAllSnackSaleOutputPort.findingAllSnackSale()
                .stream()
                .filter(sale -> sale.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new EntityNotFount("No se encontro las orden"));
    }
}
