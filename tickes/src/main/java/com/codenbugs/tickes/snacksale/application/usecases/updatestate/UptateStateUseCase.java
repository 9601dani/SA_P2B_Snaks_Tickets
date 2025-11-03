package com.codenbugs.tickes.snacksale.application.usecases.updatestate;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacksale.application.inputports.FindingSnackSaleByIdInputPort;
import com.codenbugs.tickes.snacksale.application.inputports.UpdatingStateSnackSaleInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.StoringSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

@UseCase
public class UptateStateUseCase implements UpdatingStateSnackSaleInputPort {

    private final FindingSnackSaleByIdInputPort findingSnackSaleByIdInputPort;
    private final StoringSnackSaleOutputPort storingSnackSaleOutputPort;

    @Autowired
    public UptateStateUseCase(FindingSnackSaleByIdInputPort findingSnackSaleByIdInputPort, StoringSnackSaleOutputPort storingSnackSaleOutputPort) {
        this.findingSnackSaleByIdInputPort = findingSnackSaleByIdInputPort;
        this.storingSnackSaleOutputPort = storingSnackSaleOutputPort;
    }


    @Override
    public SnacksSaleDomainEntity updateState(UpdateStateDto dto) {
        SnacksSaleDomainEntity order = findingSnackSaleByIdInputPort.findById(dto.getId());

        order.setStatus(dto.getStatus());

        return storingSnackSaleOutputPort.save(order);
    }
}
