package com.codenbugs.tickes.snacksale.application.inputports;

import com.codenbugs.tickes.snacksale.domain.SnacksSaleDomainEntity;

import java.util.UUID;

public interface RetryPaymentInputPort {
    SnacksSaleDomainEntity retryPayment(UUID id, UUID walletId);
}
