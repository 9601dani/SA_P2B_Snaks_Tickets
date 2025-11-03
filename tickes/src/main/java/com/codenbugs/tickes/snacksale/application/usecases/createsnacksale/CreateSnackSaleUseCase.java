package com.codenbugs.tickes.snacksale.application.usecases.createsnacksale;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.snacksale.application.inputports.CreatingSnackSaleInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.StoringSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.application.outputports.events.PaySnackTicketEventPort;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;

@UseCase
public class CreateSnackSaleUseCase implements CreatingSnackSaleInputPort {

    private final StoringSnackSaleOutputPort storingSnackSaleOutputPort;
    private final PaySnackTicketEventPort paySnackTicketEventPort;

    @Autowired
    public CreateSnackSaleUseCase(StoringSnackSaleOutputPort storingSnackSaleOutputPort, PaySnackTicketEventPort paySnackTicketEventPort) {
        this.storingSnackSaleOutputPort = storingSnackSaleOutputPort;
        this.paySnackTicketEventPort = paySnackTicketEventPort;
    }


    @Override
    public SnacksSaleDomainEntity create(CreateSnackSaleDto dto) {
        SnacksSaleDomainEntity snacksSale = dto.toDomain(UUID.randomUUID());
        SnacksSaleDomainEntity savedSnackSale = storingSnackSaleOutputPort.save(snacksSale);

        savedSnackSale.setWalletId(snacksSale.getWalletId());

        try {
            paySnackTicketEventPort.paySnackSaleEvent(savedSnackSale, savedSnackSale.getId());
        } catch (Exception e) {
            System.err.println("Error enviando evento de pago SnackSale: " + e.getMessage());
        }

        return savedSnackSale;
    }
}
