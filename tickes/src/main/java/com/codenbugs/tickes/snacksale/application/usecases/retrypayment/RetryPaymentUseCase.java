package com.codenbugs.tickes.snacksale.application.usecases.retrypayment;

import com.codenbugs.tickes.common.application.annotations.UseCase;
import com.codenbugs.tickes.common.application.exception.EntityNotFount;
import com.codenbugs.tickes.snacksale.application.inputports.FindingSnackSaleByIdInputPort;
import com.codenbugs.tickes.snacksale.application.inputports.RetryPaymentInputPort;
import com.codenbugs.tickes.snacksale.application.outputports.events.PaySnackTicketEventPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.FindingSnackSaleByIdOutputPort;
import com.codenbugs.tickes.snacksale.application.outputports.persistence.StoringSnackSaleOutputPort;
import com.codenbugs.tickes.snacksale.domain.SnackSaleStatus;
import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Optional;
import java.util.UUID;

@UseCase
public class RetryPaymentUseCase implements RetryPaymentInputPort {
    private final FindingSnackSaleByIdOutputPort findingSnackSaleByIdOutputPort;
    private PaySnackTicketEventPort paySnackTicketEventPort;
    private StoringSnackSaleOutputPort storingSnackSaleOutputPort;

    @Autowired
    public RetryPaymentUseCase(FindingSnackSaleByIdOutputPort findingSnackSaleByIdOutputPort, PaySnackTicketEventPort paySnackTicketEventPort,
                               StoringSnackSaleOutputPort storingSnackSaleOutputPort) {
        this.findingSnackSaleByIdOutputPort = findingSnackSaleByIdOutputPort;
        this.paySnackTicketEventPort = paySnackTicketEventPort;
        this.storingSnackSaleOutputPort = storingSnackSaleOutputPort;
    }

    @Override
    public SnacksSaleDomainEntity retryPayment(UUID id, UUID walletId) {
        SnacksSaleDomainEntity orderOptional = this.findingSnackSaleByIdOutputPort.findById(id);

        if(orderOptional == null) {
            throw new EntityNotFount("No se encontro la orden");
        }

        orderOptional.setStatus(SnackSaleStatus.PENDING_PAYMENT);

        SnacksSaleDomainEntity savedOrder = this.storingSnackSaleOutputPort.save(orderOptional);

        savedOrder.setWalletId(walletId);

        try {
            paySnackTicketEventPort.paySnackSaleEvent(savedOrder, savedOrder.getId());
        } catch (Exception e) {
            System.err.println("Error enviando evento de pago: " + e.getMessage());
        }

        return savedOrder;

    }
}
