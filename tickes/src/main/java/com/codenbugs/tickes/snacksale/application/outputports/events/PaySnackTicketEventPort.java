package com.codenbugs.tickes.snacksale.application.outputports.events;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

import java.util.UUID;

public interface PaySnackTicketEventPort {
    void paySnackSaleEvent(SnacksSaleDomainEntity entity, UUID idSnackSale);
}
